package br.com.clinica.model.repositories;


import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import br.com.clinica.model.entities.Prontuario;

public class ProntuarioRepository implements Repository<Prontuario, Integer> {

    @Override
    public void create(Prontuario p) throws SQLException {
        String sql = "INSERT INTO prontuarios (descricao, observacao, consulta_codigo) VALUES (?, ?, ?)";
        try (PreparedStatement pstm = ConnectionManager.getCurrentConnection().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstm.setString(1, p.getDescricao());
            pstm.setString(2, p.getObservacao());
            pstm.setInt(3, p.getConsulta().getCodigo());
            pstm.execute();
            
            try (ResultSet rs = pstm.getGeneratedKeys()) {
                if (rs.next()) {
                    p.setCodigo(rs.getInt(1));
                }
            }
        }
    }

    public Prontuario findByConsultaCodigo(int consultaCodigo) throws SQLException {
        String sql = "SELECT * FROM prontuarios WHERE consulta_codigo = ?";
        try (PreparedStatement pstm = ConnectionManager.getCurrentConnection().prepareStatement(sql)) {
            pstm.setInt(1, consultaCodigo);
            try (ResultSet rs = pstm.executeQuery()) {
                if (rs.next()) {
                    Prontuario p = new Prontuario();
                    p.setCodigo(rs.getInt("codigo"));
                    p.setDescricao(rs.getString("descricao"));
                    p.setObservacao(rs.getString("observacao"));
                    return p;
                }
            }
        }
        return null;
    }

    @Override public Prontuario read(Integer k) throws SQLException { return null; }
    @Override public void update(Prontuario c) throws SQLException {}
    @Override public void delete(Integer k) throws SQLException {}
    @Override public List<Prontuario> readAll() throws SQLException { return null; }
}
