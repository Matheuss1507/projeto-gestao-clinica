package br.com.clinica.model.repositories;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import br.com.clinica.model.entities.Paciente;

public class PacienteRepository implements Repository<Paciente, String> {

	@Override
	public void create(Paciente p) throws SQLException {
		String sql = "INSERT INTO pacientes (cpf, nome, endereco, contato, plano_saude) VALUES (?, ?, ?, ?, ?)";
		try (PreparedStatement pstm = ConnectionManager.getCurrentConnection().prepareStatement(sql)) {
			pstm.setString(1, p.getCpf());
			pstm.setString(2, p.getNome());
			pstm.setString(3, p.getEndereco());
			pstm.setString(4, p.getContato());
			pstm.setString(5, p.getPlanoSaude());
			pstm.execute();
		}
	}

	@Override
	public Paciente read(String cpf) throws SQLException {
		String sql = "SELECT * FROM pacientes WHERE cpf = ?";
		try (PreparedStatement pstm = ConnectionManager.getCurrentConnection().prepareStatement(sql)) {
			pstm.setString(1, cpf);
			try (ResultSet rs = pstm.executeQuery()) {
				if (rs.next()) {
					Paciente p = new Paciente();
					p.setCpf(rs.getString("cpf"));
					p.setNome(rs.getString("nome"));
					p.setEndereco(rs.getString("endereco"));
					p.setContato(rs.getString("contato"));
					p.setPlanoSaude(rs.getString("plano_saude"));
					return p;
				}
			}
		}
		return null;
	}

	@Override
	public void update(Paciente p) throws SQLException {
		String sql = "UPDATE pacientes SET nome = ?, endereco = ?, contato = ?, plano_saude = ? WHERE cpf = ?";
		try (PreparedStatement pstm = ConnectionManager.getCurrentConnection().prepareStatement(sql)) {
			pstm.setString(1, p.getNome());
			pstm.setString(2, p.getEndereco());
			pstm.setString(3, p.getContato());
			pstm.setString(4, p.getPlanoSaude());
			pstm.setString(5, p.getCpf());
			pstm.execute();
		}
	}

	@Override
	public void delete(String cpf) throws SQLException {
		String sql = "DELETE FROM pacientes WHERE cpf = ?";
		try (PreparedStatement pstm = ConnectionManager.getCurrentConnection().prepareStatement(sql)) {
			pstm.setString(1, cpf);
			pstm.execute();
		}
	}

	@Override
	public List<Paciente> readAll() throws SQLException {
		String sql = "SELECT * FROM pacientes";
		List<Paciente> lista = new ArrayList<>();
		try (PreparedStatement pstm = ConnectionManager.getCurrentConnection().prepareStatement(sql);
				ResultSet rs = pstm.executeQuery()) {
			while (rs.next()) {
				Paciente p = new Paciente();
				p.setCpf(rs.getString("cpf"));
				p.setNome(rs.getString("nome"));
				p.setEndereco(rs.getString("endereco"));
				p.setContato(rs.getString("contato"));
				p.setPlanoSaude(rs.getString("plano_saude"));
				lista.add(p);
			}
		}
		return lista;
	}
}