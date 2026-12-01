package DAO;

import entidades.Compromisso;
import entidades.Contato;
import entidades.Local;
import interfaces.ICRUDcompromisso;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import utils.ConectaDB;

public class CompromissoDao implements ICRUDcompromisso {

    @Override
    public Compromisso inserir(Compromisso cp) {
        String sql = "INSERT INTO tb_compromissos (id_contato, id_local, data, hora, observacao) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConectaDB.getConexao(); PreparedStatement stm = conn.prepareStatement(sql)) {

            stm.setInt(1, cp.getContato().getId());
            stm.setInt(2, cp.getLocal().getId());
            stm.setString(3, cp.getData());
            stm.setString(4, cp.getHora());
            stm.setString(5, cp.getObservacao());
            stm.execute();

            return cp;

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
        return null;
    }

    @Override
    public Compromisso alterar(Compromisso cp) {
        String sql = "UPDATE tb_compromissos SET id_contato = ?, id_local = ?, data = ?, hora = ?, observacao = ? WHERE id = ?";
        try (Connection conn = ConectaDB.getConexao(); PreparedStatement stm = conn.prepareStatement(sql)) {

            stm.setInt(1, cp.getContato().getId());
            stm.setInt(2, cp.getLocal().getId());
            stm.setString(3, cp.getData());
            stm.setString(4, cp.getHora());
            stm.setString(5, cp.getObservacao());
            stm.setInt(6, cp.getId());

            int linhasAfetadas = stm.executeUpdate();
            if (linhasAfetadas > 0) {
                return cp;
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
        return null;
    }

    @Override
    public void deletar(int id) {
        String sql = "DELETE FROM tb_compromissos WHERE id = ?";
        try (Connection conn = ConectaDB.getConexao(); PreparedStatement stm = conn.prepareStatement(sql)) {

            stm.setInt(1, id);
            stm.executeUpdate();

        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage(), ex);
        }
    }

    @Override
    public Compromisso consultar(int id) {
        String sql = "SELECT c.id, c.data, c.hora, c.observacao, "
                   + "ct.id AS id_contato, ct.nome AS nome_contato, "
                   + "lc.id AS id_local, lc.nome AS nome_local "
                   + "FROM tb_compromissos c "
                   + "INNER JOIN tb_contatos ct ON c.id_contato = ct.id "
                   + "INNER JOIN tb_locais lc ON c.id_local = lc.id "
                   + "WHERE c.id = ?";

        try (Connection conn = ConectaDB.getConexao(); PreparedStatement stm = conn.prepareStatement(sql)) {

            stm.setInt(1, id);
            ResultSet rs = stm.executeQuery();
            if (rs.next()) {
                return montarCompromisso(rs);
            }

        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage(), ex);
        }
        return null;
    }

    @Override
    public List<Compromisso> consultar() {
        List<Compromisso> lista = new ArrayList<>();
        String sql = "SELECT c.id, c.data, c.hora, c.observacao, "
                   + "ct.id AS id_contato, ct.nome AS nome_contato, "
                   + "lc.id AS id_local, lc.nome AS nome_local "
                   + "FROM tb_compromissos c "
                   + "INNER JOIN tb_contatos ct ON c.id_contato = ct.id "
                   + "INNER JOIN tb_locais lc ON c.id_local = lc.id "
                   + "ORDER BY c.id";

        try (Connection conn = ConectaDB.getConexao(); PreparedStatement stm = conn.prepareStatement(sql)) {

            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                lista.add(montarCompromisso(rs));
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return lista;
    }

    private Compromisso montarCompromisso(ResultSet rs) throws SQLException {
        Contato ct = new Contato();
        ct.setId(rs.getInt("id_contato"));
        ct.setNome(rs.getString("nome_contato"));

        Local lc = new Local();
        lc.setId(rs.getInt("id_local"));
        lc.setNome(rs.getString("nome_local"));

        Compromisso cp = new Compromisso();
        cp.setId(rs.getInt("id"));
        cp.setContato(ct);
        cp.setLocal(lc);
        cp.setData(rs.getString("data"));
        cp.setHora(rs.getString("hora"));
        cp.setObservacao(rs.getString("observacao"));

        return cp;
    }
}
