/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.ulbra.dao;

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
public class UsuarioDAOImpl implements UsuarioDAO {
    
    
    public void salvar(Usuario usuario){
        String sql = "INSERT INTO usuario(nome, email, senha) Values(?,?,?)";
        
    try (Connection conn = ConnectionFactory.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)){
        
         stmt.setString(1, usuario.getNome());
         stmt.setString(2, usuario.getEmail());
         stmt.setString(3, usuario.getSenha());
         stmt.executeUpdate();  
         
}   catch (Exception e){
    JOptionPane.showMessageDialog(null,"Erro:"+e.getMessage());
}  
}
    public List<Usuario> listar(){
        String sql = "SELECT * FROM usuario";
        List<Usuario> lista = new ArrayList<>();
        
        try (Connection conn = ConnectionFactory.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()){
                Usuario u = new Usuario(
                        rs.getLong("id_usuario"),
                        rs.getString("nome"),
                        rs.getString("email"),
                        rs.getString("senha")
                );
                lista.add(u);
            }
        } catch (Exception e){
            throw new RuntimeException(e);
        }
        return lista;
    }
    public Usuario buscarPorNome(String nome){
        String sql = "SELECT * FROM usuario WHERE nome = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nome);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()){
                return new Usuario(
                        rs.getLong("id_usuario"),
                        rs.getString("nome"),
                        rs.getString("email"),
                        rs.getString("senha")
                );
            }
             
    } catch (Exception e){
        throw new RuntimeException(e);
    }
        return null;
}
    public void atualizar (Usuario usuario){
        String sql = "UPDATE usuario SET nome=?, email=?, senha=? WHERE id_usuario=?";
        
         try (Connection conn = ConnectionFactory.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
             
             stmt.setString(1, usuario.getNome());
             stmt.setString(2, usuario.getEmail());
             stmt.setString(3, usuario.getSenha());
             stmt.setLong(4, usuario.getId());
             
             stmt.executeUpdate();
             
         } catch (Exception e){
             throw new RuntimeException(e);
         }
    }
    public void excluir (Long id_usuario){
        String sql = "DELETE FROM usuario WHERE id_usuario = ?";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id_usuario);
            stmt.executeUpdate();
            
        } catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
