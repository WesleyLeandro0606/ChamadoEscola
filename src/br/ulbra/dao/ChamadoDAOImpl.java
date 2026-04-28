package br.ulbra.dao;

import br.ulbra.model.Chamado;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.List;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class ChamadoDAOImpl implements ChamadoDao {

    public void salvar(Chamado chamado) {

        String sql = "INSERT INTO chamado_tecnico "
                + "(solicitante, sala, equipamentoTag, problemaRelato, "
                + "diagnosticoTecnico, prioridade, status, dataAbertura) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, chamado.getSolicitante());
            stmt.setString(2, chamado.getSala());
            stmt.setString(3, chamado.getEquipamentoTag());
            stmt.setString(4, chamado.getProblemaRelato());
            stmt.setString(5, chamado.getDiagnosticoTecnico());
            stmt.setString(6, chamado.getPrioridade());
            stmt.setString(7, chamado.getStatus());
            stmt.setString(8, chamado.getDataAbertura());

            stmt.executeUpdate();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro: " + e.getMessage());
        }
    }

    public List<Chamado> listar() {

        String sql = "SELECT * FROM chamado_tecnico";
        List<Chamado> lista = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                Chamado u = new Chamado(
                        rs.getLong("id"),
                        rs.getString("solicitante"),
                        rs.getString("sala"),
                        rs.getString("equipamentoTag"),
                        rs.getString("problemaRelato"),
                        rs.getString("diagnosticoTecnico"),
                        rs.getString("prioridade"),
                        rs.getString("status"),
                        rs.getString("dataAbertura")
                );

                lista.add(u);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return lista;
    }

    public Chamado buscarPorId(Long id) {

        String sql = "SELECT * FROM chamado_tecnico WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                return new Chamado(
                        rs.getLong("id"),
                        rs.getString("solicitante"),
                        rs.getString("sala"),
                        rs.getString("equipamentoTag"),
                        rs.getString("problemaRelato"),
                        rs.getString("diagnosticoTecnico"),
                        rs.getString("prioridade"),
                        rs.getString("status"),
                        rs.getString("dataAbertura")
                );
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    public void atualizar(Chamado chamado) {

        String sql = "UPDATE chamado_tecnico SET "
                + "solicitante=?, sala=?, equipamentoTag=?, "
                + "problemaRelato=?, diagnosticoTecnico=?, "
                + "prioridade=?, status=?, dataAbertura=? "
                + "WHERE id=?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, chamado.getSolicitante());
            stmt.setString(2, chamado.getSala());
            stmt.setString(3, chamado.getEquipamentoTag());
            stmt.setString(4, chamado.getProblemaRelato());
            stmt.setString(5, chamado.getDiagnosticoTecnico());
            stmt.setString(6, chamado.getPrioridade());
            stmt.setString(7, chamado.getStatus());
            stmt.setString(8, chamado.getDataAbertura());
            stmt.setLong(9, chamado.getId());

            stmt.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void excluir(Long id) {

        String sql = "DELETE FROM chamado_tecnico WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            stmt.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}