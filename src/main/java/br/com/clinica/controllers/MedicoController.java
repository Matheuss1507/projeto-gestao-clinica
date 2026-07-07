package br.com.clinica.controllers;


import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import br.com.clinica.model.entities.Consulta;
import br.com.clinica.model.entities.ItemReceituario;
import br.com.clinica.model.entities.Medico;
import br.com.clinica.model.entities.Prontuario;
import br.com.clinica.model.entities.Receituario;
import br.com.clinica.model.repositories.RepositoryFacade;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/medico")
public class MedicoController {

    @Autowired
    private HttpSession session;

    @Autowired
    private RepositoryFacade facade;

    @GetMapping("/login")
    public String loginForm() {
        return "medico/login";
    }

    @PostMapping("/login")
    public String login(@RequestParam("crm") String crm, @RequestParam("senha") String senha, Model m) {
        try {
            Medico med = facade.loginMedico(crm, senha);
            if (med != null) {
                session.setAttribute("loggedMedico", med);
                return "redirect:/medico/dashboard";
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        m.addAttribute("msg", "CRM ou Senha incorretos.");
        return "medico/login";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model m) {
        Medico med = (Medico) session.getAttribute("loggedMedico");
        if (med == null) return "redirect:/medico/login";
        
        try {
            m.addAttribute("consultas", facade.findConsultasPendentesPorMedico(med.getCrm()));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "medico/dashboard";
    }

    @GetMapping("/consulta/{id}")
    public String realizarConsulta(@PathVariable("id") int id, Model m) {
        Medico med = (Medico) session.getAttribute("loggedMedico");
        if (med == null) return "redirect:/medico/login";

        try {
            Consulta c = facade.readConsulta(id);
            m.addAttribute("consulta", c);
            m.addAttribute("medicamentos", facade.readAllMedicamentos());
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "medico/atendimento";
    }

    @PostMapping("/consulta/salvar")
    public String salvarAtendimento(@RequestParam("consultaCodigo") int consultaCodigo,
                                    @RequestParam("descricaoProntuario") String descProntuario,
                                    @RequestParam("obsProntuario") String obsProntuario,
                                    @RequestParam(value = "medicamentoCodigo", required = false) Integer medCodigo,
                                    @RequestParam(value = "dosagem", required = false) Integer dosagem,
                                    @RequestParam(value = "intervalo", required = false) Integer intervalo,
                                    @RequestParam(value = "obsReceita", required = false) String obsReceita) {
        try {
            Consulta c = facade.readConsulta(consultaCodigo);
            
            Prontuario p = new Prontuario();
            p.setDescricao(descProntuario);
            p.setObservacao(obsProntuario);
            p.setConsulta(c);

            Receituario r = null;
            if (medCodigo != null && medCodigo > 0) {
                r = new Receituario();
                r.setObservacao(obsReceita);
                
                ItemReceituario item = new ItemReceituario();
                item.setDosagem(dosagem != null ? dosagem : 0);
                item.setIntervaloEntreDoses(intervalo != null ? intervalo : 0);
                item.setMedicamento(facade.readMedicamento(medCodigo));
                
                List<ItemReceituario> itens = new ArrayList<>();
                itens.add(item);
                r.setItens(itens);
            }

            facade.salvarAtendimento(p, r);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "redirect:/medico/dashboard";
    }

    @GetMapping("/historico")
    public String historico(Model m) {
        Medico med = (Medico) session.getAttribute("loggedMedico");
        if (med == null) return "redirect:/medico/login";

        try {
            List<Consulta> realizadas = facade.findConsultasRealizadasPorMedico(med.getCrm());
            m.addAttribute("consultas", realizadas);
            
            for (Consulta c : realizadas) {
                Prontuario p = facade.findProntuarioByConsulta(c.getCodigo());
                c.setObservacao(p != null ? p.getDescricao() : "Sem registro"); 
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "medico/historico";
    }

    @GetMapping("/logout")
    public String logout() {
        session.removeAttribute("loggedMedico");
        return "redirect:/";
    }
}