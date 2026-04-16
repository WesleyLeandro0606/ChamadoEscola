package br.ulbra.dao;

import br.ulbra.model.Chamado;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.List;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class ChamadoDAOImpl implements ChamadoDao  {
/*
    id solicitante sala equipamento_tab problema_relatado diagnostico_tecnico 
    prioridade status  data_abertura
*/
    
    
    
    public void salvar(Chamado chamado) {
        String sql = "INSERT INTO tecnicoti (solicitante, sala, equipamento_tab,"
                + " problema_relatado, diagnostico_tecnico, prioridade, status, data_abertura ) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
       // JOptionPane.showMessageDialog(null, sql);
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
            JOptionPane.showMessageDialog(null, "Erro:"+e.getMessage());
        }
    }

    public List<Chamado> listar() {
        String sql = "SELECT * FROM tecnicoti";
        List<Chamado> lista = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Chamado u = new Chamado(
                        rs.getLong("id"),
                        rs.getString("solicitante"),
                        rs.getString("sala"),
                        rs.getString("equipamento_tab"),
                        rs.getString("problema_relatado"),
                        rs.getString("diagnostico_tecnico"),
                        rs.getString("prioridade"),
                        rs.getString("status"),
                        rs.getString("data_abertura")
                );
                lista.add(u);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return lista;
    }

    public Chamado buscarPorId(Long id) {
        String sql = "SELECT * FROM tecnicoti WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Chamado(
                        rs.getLong("id"),
                        rs.getString("solicitante"),
                        rs.getString("sala"),
                        rs.getString("equipamento_tab"),
                        rs.getString("problema_relatado"),
                        rs.getString("diagnostico_tecnico"),
                        rs.getString("prioridade"),
                        rs.getString("status"),
                        rs.getString("data_abertura")
                );
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return null;
    }
    /*
    String solicitante, String sala, String equipamentoTag,String problemaRelato, 
            String diagnosticoTecnico,String prioridade, String status, String data_abertura
*/
    public void atualizar(Chamado chamado) {

    String sql = "UPDATE tecnicoti SET solicitante=?, sala=?, equipamento_tab=?, "
            + "problema_relatado=?, diagnostico_tecnico=?, prioridade=?, "
            + "status=?, data_abertura=? WHERE id=?";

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
        String sql = "DELETE FROM tecnicoti WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            stmt.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

   
}