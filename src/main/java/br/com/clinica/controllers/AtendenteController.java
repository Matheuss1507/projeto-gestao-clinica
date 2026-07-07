package br.com.clinica.controllers;

import java.sql.SQLException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import br.com.clinica.model.entities.Consulta;
import br.com.clinica.model.entities.Medicamento;
import br.com.clinica.model.entities.Medico;
import br.com.clinica.model.entities.Paciente;
import br.com.clinica.model.repositories.RepositoryFacade;

@Controller
@RequestMapping("/atendente")
public class AtendenteController {

	@Autowired
	private RepositoryFacade facade;

	@GetMapping("/medicos")
	public String listarMedicos(Model m) {
		try {
			m.addAttribute("medicos", facade.readAllMedicos());
			m.addAttribute("medico", new Medico());
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return "atendente/medicos";
	}

	@PostMapping("/medicos/salvar")
	public String salvarMedico(Medico medico) {
		try {
			if (facade.readMedico(medico.getCrm()) != null) {
				facade.update(medico);
			} else {
				facade.create(medico);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return "redirect:/atendente/medicos";
	}

	@GetMapping("/medicos/excluir/{crm}")
	public String excluirMedico(@PathVariable("crm") String crm) {
		try {
			facade.deleteMedico(crm);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return "redirect:/atendente/medicos";
	}

	@GetMapping("/pacientes")
	public String listarPacientes(Model m) {
		try {
			m.addAttribute("pacientes", facade.readAllPacientes());
			m.addAttribute("paciente", new Paciente());
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return "atendente/pacientes";
	}

	@PostMapping("/pacientes/salvar")
	public String salvarPaciente(Paciente paciente) {
		try {
			if (facade.readPaciente(paciente.getCpf()) != null) {
				facade.update(paciente);
			} else {
				facade.create(paciente);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return "redirect:/atendente/pacientes";
	}

	@GetMapping("/pacientes/excluir/{cpf}")
	public String excluirPaciente(@PathVariable("cpf") String cpf) {
		try {
			facade.deletePaciente(cpf);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return "redirect:/atendente/pacientes";
	}

	@GetMapping("/medicamentos")
	public String listarMedicamentos(Model m) {
		try {
			m.addAttribute("medicamentos", facade.readAllMedicamentos());
			m.addAttribute("medicamento", new Medicamento());
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return "atendente/medicamentos";
	}

	@PostMapping("/medicamentos/salvar")
	public String salvarMedicamento(Medicamento medicamento) {
		try {
			if (medicamento.getCodigo() > 0) {
				facade.update(medicamento);
			} else {
				facade.create(medicamento);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return "redirect:/atendente/medicamentos";
	}

	@GetMapping("/medicamentos/excluir/{codigo}")
	public String excluirMedicamento(@PathVariable("codigo") int codigo) {
		try {
			facade.deleteMedicamento(codigo);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return "redirect:/atendente/medicamentos";
	}

	@GetMapping("/consultas")
	public String listarConsultas(Model m) {
		try {
			m.addAttribute("consultas", facade.readAllConsultas());
			m.addAttribute("pacientes", facade.readAllPacientes());
			m.addAttribute("medicos", facade.readAllMedicos());
			m.addAttribute("consulta", new Consulta());
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return "atendente/consultas";
	}

	@PostMapping("/consultas/salvar")
	public String salvarConsulta(Consulta consulta, @RequestParam("pacienteCpf") String pacienteCpf,
			@RequestParam("medicoCrm") String medicoCrm) {
		try {
			consulta.setPaciente(facade.readPaciente(pacienteCpf));
			consulta.setMedico(facade.readMedico(medicoCrm));
			facade.create(consulta);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return "redirect:/atendente/consultas";
	}

	@GetMapping("/consultas/excluir/{codigo}")
	public String excluirConsulta(@PathVariable("codigo") int codigo) {
		try {
			facade.deleteConsulta(codigo);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return "redirect:/atendente/consultas";
	}
}
