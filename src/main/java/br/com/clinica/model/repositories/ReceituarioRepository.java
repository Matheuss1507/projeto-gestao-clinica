package br.com.clinica.model.repositories;


import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import br.com.clinica.model.entities.ItemReceituario;
import br.com.clinica.model.entities.Receituario;

public class ReceituarioRepository implements Repository<Receituario, Integer> {

    @Override
    public void create(Receituario r) throws SQLException {
        String sql = "INSERT INTO receituarios (observacao, prontuario_codigo) VALUES (?, ?)";
        try (PreparedStatement pstm = ConnectionManager.getCurrentConnection().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstm.setString(1, r.getObservacao());
            pstm.setInt(2, r.getProntuario().getCodigo());
            pstm.execute();
            
            try (ResultSet rs = pstm.getGeneratedKeys()) {
                if (rs.next()) {
                    r.setCodigo(rs.getInt(1));
                }
            }
            
            // Grava os itens da receita (relacionamento 1..*)
            String sqlItem = "INSERT INTO itens_receituario (dosagem, intervalo_entre_doses, observacao, medicamento_codigo, receituario_codigo) VALUES (?, ?, ?, ?, ?)";
            for (ItemReceituario item : r.getItens()) {
                try (PreparedStatement pstmItem = ConnectionManager.getCurrentConnection().prepareStatement(sqlItem)) {
                    pstmItem.setInt(1, item.getDosagem());
                    pstmItem.setInt(2, item.getIntervaloEntreDoses());
                    pstmItem.setString(3, item.getObservacao());
                    pstmItem.setInt(4, item.getMedicamento().getCodigo());
                    pstmItem.setInt(5, r.getCodigo());
                    pstmItem.execute();
                }
            }
        }
    }

    public Receituario findByProntuarioCodigo(int prontuarioCodigo) throws SQLException {
        String sql = "SELECT * FROM receituarios WHERE prontuario_codigo = ?";
        try (PreparedStatement pstm = ConnectionManager.getCurrentConnection().prepareStatement(sql)) {
            pstm.setInt(1, prontuarioCodigo);
            try (ResultSet rs = pstm.executeQuery()) {
                if (rs.next()) {
                    Receituario r = new Receituario();
                    r.setCodigo(rs.getInt("codigo"));
                    r.setObservacao(rs.getString("observacao"));
                    r.setItens(findItensByReceituario(r.getCodigo()));
                    return r;
                }
            }
        }
        return null;
    }

    private List<ItemReceituario> findItensByReceituario(int recCodigo) throws SQLException {
        String sql = "SELECT * FROM itens_receituario WHERE receituario_codigo = ?";
        List<ItemReceituario> itens = new ArrayList<>();
        try (PreparedStatement pstm = ConnectionManager.getCurrentConnection().prepareStatement(sql)) {
            pstm.setInt(1, recCodigo);
            try (ResultSet rs = pstm.executeQuery()) {
                while (rs.next()) {
                    ItemReceituario item = new ItemReceituario();
                    item.setCodigo(rs.getInt("codigo"));
                    item.setDosagem(rs.getInt("dosagem"));
                    item.setIntervaloEntreDoses(rs.getInt("intervalo_entre_doses"));
                    item.setObservacao(rs.getString("observacao"));
                    item.setMedicamento(new MedicamentoRepository().read(rs.getInt("medicamento_codigo")));
                    itens.add(item);
                }
            }
        }
        return itens;
    }

    @Override public Receituario read(Integer k) throws SQLException { return null; }
    @Override public void update(Receituario c) throws SQLException {}
    @Override public void delete(Integer k) throws SQLException {}
    @Override public List<Receituario> readAll() throws SQLException { return null; }
}