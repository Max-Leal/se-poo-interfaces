package DAO;

import entidades.Local;
import interfaces.ICRUDlocal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import utils.ConectaDB;

public class LocalDao implements ICRUDlocal {

    @Override
    public Local inserir(Local lc) {
        String sql = "INSERT INTO tb_locais (nome, endereco, nome_responsavel, celular_responsavel, email_responsavel) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConectaDB.getConexao(); PreparedStatement stm = conn.prepareStatement(sql)) {

            stm.setString(1, lc.getNome());
            stm.setString(2, lc.getEndereco());
            stm.setString(3, lc.getNomeResponsavel());
            stm.setString(4, lc.getCelularResponsavel());
            stm.setString(5, lc.getEmailResponsavel());
            stm.execute();

            return lc;

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
        return null;
    }

    @Override
    public Local alterar(Local lc) {
        String sql = "UPDATE tb_locais SET nome = ?, endereco = ?, nome_responsavel = ?, celular_responsavel = ?, email_responsavel = ? WHERE id = ?";
        try (Connection conn = ConectaDB.getConexao(); PreparedStatement stm = conn.prepareStatement(sql)) {

            stm.setString(1, lc.getNome());
            stm.setString(2, lc.getEndereco());
            stm.setString(3, lc.getNomeResponsavel());
            stm.setString(4, lc.getCelularResponsavel());
            stm.setString(5, lc.getEmailResponsavel());
            stm.setInt(6, lc.getId());

            int linhasAfetadas = stm.executeUpdate();
            if (linhasAfetadas > 0) {
                return lc;
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
        return null;
    }

    @Override
    public void deletar(int id) {
        String sql = "DELETE FROM tb_locais WHERE id = ?";
        try (Connection conn = ConectaDB.getConexao(); PreparedStatement stm = conn.prepareStatement(sql)) {

            stm.setInt(1, id);
            stm.executeUpdate();

        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage(), ex);
        }
    }

    @Override
    public Local consultar(int id) {
        String sql = "SELECT * FROM tb_locais WHERE id = ?";
        try (Connection conn = ConectaDB.getConexao(); PreparedStatement stm = conn.prepareStatement(sql)) {

            stm.setInt(1, id);
            ResultSet rs = stm.executeQuery();
            if (rs.next()) {
                Local lc = new Local();
                lc.setId(rs.getInt("id"));
                lc.setNome(rs.getString("nome"));
                lc.setEndereco(rs.getString("endereco"));
                lc.setNomeResponsavel(rs.getString("nome_responsavel"));
                lc.setCelularResponsavel(rs.getString("celular_responsavel"));
                lc.setEmailResponsavel(rs.getString("email_responsavel"));
                return lc;
            }

        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage(), ex);
        }
        return null;
    }

    @Override
    public List<Local> consultar() {
        List<Local> lista = new ArrayList<>();
        String sql = "SELECT * FROM tb_locais";
        try (Connection conn = ConectaDB.getConexao(); PreparedStatement stm = conn.prepareStatement(sql)) {

            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                Local lc = new Local();
                lc.setId(rs.getInt("id"));
                lc.setNome(rs.getString("nome"));
                lc.setEndereco(rs.getString("endereco"));
                lc.setNomeResponsavel(rs.getString("nome_responsavel"));
                lc.setCelularResponsavel(rs.getString("celular_responsavel"));
                lc.setEmailResponsavel(rs.getString("email_responsavel"));
                lista.add(lc);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return lista;
    }
}