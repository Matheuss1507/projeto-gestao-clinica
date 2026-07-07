package br.com.clinica.model.repositories;

import java.sql.SQLException;
import java.util.List;

import br.com.clinica.model.entities.Consulta;
import br.com.clinica.model.entities.Medicamento;
import br.com.clinica.model.entities.Medico;
import br.com.clinica.model.entities.Paciente;
import br.com.clinica.model.entities.Prontuario;
import br.com.clinica.model.entities.Receituario;

@org.springframework.stereotype.Repository
public class RepositoryFacade {

	private Repository<Medico, String> medicoRepository;
	private Repository<Paciente, String> pacienteRepository;
	private Repository<Medicamento, Integer> medicamentoRepository;
	private Repository<Consulta, Integer> consultaRepository;

	public RepositoryFacade() {
		this.medicoRepository = new MedicoRepository();
		this.pacienteRepository = new PacienteRepository();
		this.medicamentoRepository = new MedicamentoRepository();
		this.consultaRepository = new ConsultaRepository();
	}


	public void create(Medico m) throws SQLException {
		this.medicoRepository.create(m);
	}

	public void update(Medico m) throws SQLException {
		this.medicoRepository.update(m);
	}

	public Medico readMedico(String crm) throws SQLException {
		return this.medicoRepository.read(crm);
	}

	public void deleteMedico(String crm) throws SQLException {
		this.medicoRepository.delete(crm);
	}

	public List<Medico> readAllMedicos() throws SQLException {
		return this.medicoRepository.readAll();
	}

	public Medico loginMedico(String crm, String senha) throws SQLException {
		return ((MedicoRepository) this.medicoRepository).login(crm, senha);
	}


	public void create(Paciente p) throws SQLException {
		this.pacienteRepository.create(p);
	}

	public void update(Paciente p) throws SQLException {
		this.pacienteRepository.update(p);
	}

	public Paciente readPaciente(String cpf) throws SQLException {
		return this.pacienteRepository.read(cpf);
	}

	public void deletePaciente(String cpf) throws SQLException {
		this.pacienteRepository.delete(cpf);
	}

	public List<Paciente> readAllPacientes() throws SQLException {
		return this.pacienteRepository.readAll();
	}

	public void create(Medicamento m) throws SQLException {
		this.medicamentoRepository.create(m);
	}

	public void update(Medicamento m) throws SQLException {
		this.medicamentoRepository.update(m);
	}

	public Medicamento readMedicamento(int codigo) throws SQLException {
		return this.medicamentoRepository.read(codigo);
	}

	public void deleteMedicamento(int codigo) throws SQLException {
		this.medicamentoRepository.delete(codigo);
	}

	public List<Medicamento> readAllMedicamentos() throws SQLException {
		return this.medicamentoRepository.readAll();
	}

	public void create(Consulta c) throws SQLException {
		this.consultaRepository.create(c);
	}

	public void update(Consulta c) throws SQLException {
		this.consultaRepository.update(c);
	}

	public Consulta readConsulta(int codigo) throws SQLException {
		return this.consultaRepository.read(codigo);
	}

	public void deleteConsulta(int codigo) throws SQLException {
		this.consultaRepository.delete(codigo);
	}

	public List<Consulta> readAllConsultas() throws SQLException {
		return this.consultaRepository.readAll();
	}

	public List<Consulta> findConsultasPendentesPorMedico(String crm) throws SQLException {
		return ((ConsultaRepository) this.consultaRepository).findPendentesPorMedico(crm);
	}

	public List<Consulta> findConsultasRealizadasPorMedico(String crm) throws SQLException {
		return ((ConsultaRepository) this.consultaRepository).findRealizadasPorMedico(crm);
	}
	
	private ProntuarioRepository prontuarioRepository = new ProntuarioRepository();
	private ReceituarioRepository receituarioRepository = new ReceituarioRepository();

	public void salvarAtendimento(Prontuario p, Receituario r) throws SQLException {
	    this.prontuarioRepository.create(p);
	    if (r != null) {
	        r.setProntuario(p);
	        this.receituarioRepository.create(r);
	    }
	}

	public Prontuario findProntuarioByConsulta(int consultaCodigo) throws SQLException {
	    return this.prontuarioRepository.findByConsultaCodigo(consultaCodigo);
	}

	public Receituario findReceituarioByProntuario(int prontuarioCodigo) throws SQLException {
	    return this.receituarioRepository.findByProntuarioCodigo(prontuarioCodigo);
	}
}