package br.com.clinica.model.repositories;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import br.com.clinica.model.entities.Consulta;

public class ConsultaRepository implements Repository<Consulta, Integer> {

	private Consulta mapRow(ResultSet rs) throws SQLException {
		Consulta c = new Consulta();
		c.setCodigo(rs.getInt("codigo"));
		c.setDataHora(rs.getString("data_hora"));
		c.setDataHoraVolta(rs.getString("data_hora_volta"));
		c.setObservacao(rs.getString("observacao"));

		c.setPaciente(new PacienteRepository().read(rs.getString("paciente_cpf")));
		c.setMedico(new MedicoRepository().read(rs.getString("medico_crm")));
		return c;
	}

	@Override
	public void create(Consulta c) throws SQLException {
		String sql = "INSERT INTO consultas (data_hora, data_hora_volta, observacao, paciente_cpf, medico_crm) VALUES (?, ?, ?, ?, ?)";
		try (PreparedStatement pstm = ConnectionManager.getCurrentConnection().prepareStatement(sql)) {
			pstm.setString(1, c.getDataHora());
			pstm.setString(2, c.getDataHoraVolta());
			pstm.setString(3, c.getObservacao());
			pstm.setString(4, c.getPaciente().getCpf());
			pstm.setString(5, c.getMedico().getCrm());
			pstm.execute();
		}
	}

	@Override
	public Consulta read(Integer codigo) throws SQLException {
		String sql = "SELECT * FROM consultas WHERE codigo = ?";
		try (PreparedStatement pstm = ConnectionManager.getCurrentConnection().prepareStatement(sql)) {
			pstm.setInt(1, codigo);
			try (ResultSet rs = pstm.executeQuery()) {
				if (rs.next()) {
					return mapRow(rs);
				}
			}
		}
		return null;
	}

	@Override
	public void update(Consulta c) throws SQLException {
		String sql = "UPDATE consultas SET data_hora = ?, data_hora_volta = ?, observacao = ? WHERE codigo = ?";
		try (PreparedStatement pstm = ConnectionManager.getCurrentConnection().prepareStatement(sql)) {
			pstm.setString(1, c.getDataHora());
			pstm.setString(2, c.getDataHoraVolta());
			pstm.setString(3, c.getObservacao());
			pstm.setInt(4, c.getCodigo());
			pstm.execute();
		}
	}

	@Override
	public void delete(Integer codigo) throws SQLException {
		String sql = "DELETE FROM consultas WHERE codigo = ?";
		try (PreparedStatement pstm = ConnectionManager.getCurrentConnection().prepareStatement(sql)) {
			pstm.setInt(1, codigo);
			pstm.execute();
		}
	}

	@Override
	public List<Consulta> readAll() throws SQLException {
		String sql = "SELECT * FROM consultas";
		List<Consulta> lista = new ArrayList<>();
		try (PreparedStatement pstm = ConnectionManager.getCurrentConnection().prepareStatement(sql);
				ResultSet rs = pstm.executeQuery()) {
			while (rs.next()) {
				lista.add(mapRow(rs));
			}
		}
		return lista;
	}

	public List<Consulta> findPendentesPorMedico(String crm) throws SQLException {
		String sql = "SELECT * FROM consultas WHERE medico_crm = ? AND codigo NOT IN (SELECT consulta_codigo FROM prontuarios)";
		List<Consulta> lista = new ArrayList<>();
		try (PreparedStatement pstm = ConnectionManager.getCurrentConnection().prepareStatement(sql)) {
			pstm.setString(1, crm);
			try (ResultSet rs = pstm.executeQuery()) {
				while (rs.next()) {
					lista.add(mapRow(rs));
				}
			}
		}
		return lista;
	}

	public List<Consulta> findRealizadasPorMedico(String crm) throws SQLException {
		String sql = "SELECT * FROM consultas WHERE medico_crm = ? AND codigo IN (SELECT consulta_codigo FROM prontuarios)";
		List<Consulta> lista = new ArrayList<>();
		try (PreparedStatement pstm = ConnectionManager.getCurrentConnection().prepareStatement(sql)) {
			pstm.setString(1, crm);
			try (ResultSet rs = pstm.executeQuery()) {
				while (rs.next()) {
					lista.add(mapRow(rs));
				}
			}
		}
		return lista;
	}
}