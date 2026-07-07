package br.com.clinica.model.repositories;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import br.com.clinica.model.entities.Medicamento;

public class MedicamentoRepository implements Repository<Medicamento, Integer> {

	@Override
	public void create(Medicamento m) throws SQLException {
		String sql = "INSERT INTO medicamentos (nome, dosagem, tipo_dosagem, descricao, observacao) VALUES (?, ?, ?, ?, ?)";
		try (PreparedStatement pstm = ConnectionManager.getCurrentConnection().prepareStatement(sql)) {
			pstm.setString(1, m.getNome());
			pstm.setInt(2, m.getDosagem());
			pstm.setString(3, m.getTipoDosagem());
			pstm.setString(4, m.getDescricao());
			pstm.setString(5, m.getObservacao());
			pstm.execute();
		}
	}

	@Override
	public Medicamento read(Integer codigo) throws SQLException {
		String sql = "SELECT * FROM medicamentos WHERE codigo = ?";
		try (PreparedStatement pstm = ConnectionManager.getCurrentConnection().prepareStatement(sql)) {
			pstm.setInt(1, codigo);
			try (ResultSet rs = pstm.executeQuery()) {
				if (rs.next()) {
					Medicamento m = new Medicamento();
					m.setCodigo(rs.getInt("codigo"));
					m.setNome(rs.getString("nome"));
					m.setDosagem(rs.getInt("dosagem"));
					m.setTipoDosagem(rs.getString("tipo_dosagem"));
					m.setDescricao(rs.getString("descricao"));
					m.setObservacao(rs.getString("observacao"));
					return m;
				}
			}
		}
		return null;
	}

	@Override
	public void update(Medicamento m) throws SQLException {
		String sql = "UPDATE medicamentos SET nome = ?, dosagem = ?, tipo_dosagem = ?, descricao = ?, observacao = ? WHERE codigo = ?";
		try (PreparedStatement pstm = ConnectionManager.getCurrentConnection().prepareStatement(sql)) {
			pstm.setString(1, m.getNome());
			pstm.setInt(2, m.getDosagem());
			pstm.setString(3, m.getTipoDosagem());
			pstm.setString(4, m.getDescricao());
			pstm.setString(5, m.getObservacao());
			pstm.setInt(6, m.getCodigo());
			pstm.execute();
		}
	}

	@Override
	public void delete(Integer codigo) throws SQLException {
		String sql = "DELETE FROM medicamentos WHERE codigo = ?";
		try (PreparedStatement pstm = ConnectionManager.getCurrentConnection().prepareStatement(sql)) {
			pstm.setInt(1, codigo);
			pstm.execute();
		}
	}

	@Override
	public List<Medicamento> readAll() throws SQLException {
		String sql = "SELECT * FROM medicamentos";
		List<Medicamento> lista = new ArrayList<>();
		try (PreparedStatement pstm = ConnectionManager.getCurrentConnection().prepareStatement(sql);
				ResultSet rs = pstm.executeQuery()) {
			while (rs.next()) {
				Medicamento m = new Medicamento();
				m.setCodigo(rs.getInt("codigo"));
				m.setNome(rs.getString("nome"));
				m.setDosagem(rs.getInt("dosagem"));
				m.setTipoDosagem(rs.getString("tipo_dosagem"));
				m.setDescricao(rs.getString("descricao"));
				m.setObservacao(rs.getString("observacao"));
				lista.add(m);
			}
		}
		return lista;
	}
}