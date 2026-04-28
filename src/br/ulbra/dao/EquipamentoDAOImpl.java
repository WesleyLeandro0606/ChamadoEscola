 /*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.ulbra.dao;

import br.ulbra.model.Equipamento;
import br.ulbra.model.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author laysl
 */
public class EquipamentoDAOImpl implements EquipamentoDAO {
    
    
    public void salvar(Equipamento equipamento){
        String sql = "INSERT INTO equipamento(tag_patrimonio,sala) Values(?,?)";
        
    try (Connection conn = ConnectionFactory.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)){
        
         stmt.setString(1, equipamento.getTag_patrimonio());
         stmt.setString(2, equipamento.getSala());
         stmt.executeUpdate();  
         
}   catch (Exception e){
    JOptionPane.showMessageDialog(null,"Erro:"+e.getMessage());
}  
}
    public List<Equipamento> listar(){
        String sql = "SELECT * FROM equipamento";
        List<Equipamento> lista = new ArrayList<>();
        
        try (Connection conn = ConnectionFactory.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()){
                Equipamento u = new Equipamento(
                        rs.getLong("id_equipamento"),
                        rs.getString("tag_patrimonio"),
                        rs.getString("sala")
                );
                lista.add(u);
            }
        } catch (Exception e){
            throw new RuntimeException(e);
        }
        return lista;
    }

    /**
     *
     * @param id_equipamento
     * @return
     */
   
    public Equipamento buscarPorId(Long id_equipamento){
        String sql = "SELECT * FROM equipamento WHERE id_equipamento = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id_equipamento);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()){
                return new Equipamento(
                        rs.getLong("id_equipamento"),
                        rs.getString("tag_patrimonio"),
                        rs.getString("sala")
                );
            }
             
    } catch (Exception e){
        throw new RuntimeException(e);
    }
        return null;
}
    public void atualizar (Equipamento equipamento){
        String sql = "UPDATE equipamento SET tag_patrimonio=?, sala=? WHERE id_equipamento=?";
        
         try (Connection conn = ConnectionFactory.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
             
             stmt.setString(1, equipamento.getTag_patrimonio());
             stmt.setString(2, equipamento.getSala());
             stmt.setLong(3, equipamento.getId_equipamento());
             
             stmt.executeUpdate();
             
         } catch (Exception e){
             throw new RuntimeException(e);
         }
    }
    public void excluir (Long id_equipamento){
        String sql = "DELETE FROM equipamento WHERE id_equipamento = ?";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id_equipamento);
            stmt.executeUpdate();
            
        } catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
