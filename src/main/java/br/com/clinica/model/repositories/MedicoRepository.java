package br.com.clinica.model.repositories;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import br.com.clinica.model.entities.Medico;

public class MedicoRepository implements Repository<Medico, String> {

	@Override
	public void create(Medico m) throws SQLException {
		String sql = "INSERT INTO medicos (crm, nome, especialidade, contato, senha) VALUES (?, ?, ?, ?, ?)";
		try (PreparedStatement pstm = ConnectionManager.getCurrentConnection().prepareStatement(sql)) {
			pstm.setString(1, m.getCrm());
			pstm.setString(2, m.getNome());
			pstm.setString(3, m.getEspecialidade());
			pstm.setString(4, m.getContato());
			pstm.setString(5, m.getSenha());
			pstm.execute();
		}
	}

	@Override
	public Medico read(String crm) throws SQLException {
		String sql = "SELECT * FROM medicos WHERE crm = ?";
		try (PreparedStatement pstm = ConnectionManager.getCurrentConnection().prepareStatement(sql)) {
			pstm.setString(1, crm);
			try (ResultSet rs = pstm.executeQuery()) {
				if (rs.next()) {
					Medico m = new Medico();
					m.setCrm(rs.getString("crm"));
					m.setNome(rs.getString("nome"));
					m.setEspecialidade(rs.getString("especialidade"));
					m.setContato(rs.getString("contato"));
					m.setSenha(rs.getString("senha"));
					return m;
				}
			}
		}
		return null;
	}

	@Override
	public void update(Medico m) throws SQLException {
		String sql = "UPDATE medicos SET nome = ?, especialidade = ?, contato = ?, senha = ? WHERE crm = ?";
		try (PreparedStatement pstm = ConnectionManager.getCurrentConnection().prepareStatement(sql)) {
			pstm.setString(1, m.getNome());
			pstm.setString(2, m.getEspecialidade());
			pstm.setString(3, m.getContato());
			pstm.setString(4, m.getSenha());
			pstm.setString(5, m.getCrm());
			pstm.execute();
		}
	}

	@Override
	public void delete(String crm) throws SQLException {
		String sql = "DELETE FROM medicos WHERE crm = ?";
		try (PreparedStatement pstm = ConnectionManager.getCurrentConnection().prepareStatement(sql)) {
			pstm.setString(1, crm);
			pstm.execute();
		}
	}

	@Override
	public List<Medico> readAll() throws SQLException {
		String sql = "SELECT * FROM medicos";
		List<Medico> lista = new ArrayList<>();
		try (PreparedStatement pstm = ConnectionManager.getCurrentConnection().prepareStatement(sql);
				ResultSet rs = pstm.executeQuery()) {
			while (rs.next()) {
				Medico m = new Medico();
				m.setCrm(rs.getString("crm"));
				m.setNome(rs.getString("nome"));
				m.setEspecialidade(rs.getString("especialidade"));
				m.setContato(rs.getString("contato"));
				m.setSenha(rs.getString("senha"));
				lista.add(m);
			}
		}
		return lista;
	}

	public Medico login(String crm, String senha) throws SQLException {
		String sql = "SELECT * FROM medicos WHERE crm = ? AND senha = ?";
		try (PreparedStatement pstm = ConnectionManager.getCurrentConnection().prepareStatement(sql)) {
			pstm.setString(1, crm);
			pstm.setString(2, senha);
			try (ResultSet rs = pstm.executeQuery()) {
				if (rs.next()) {
					Medico m = new Medico();
					m.setCrm(rs.getString("crm"));
					m.setNome(rs.getString("nome"));
					m.setEspecialidade(rs.getString("especialidade"));
					return m;
				}
			}
		}
		return null;
	}
}
