/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.ulbra.controller;

import br.ulbra.dao.UsuarioDAOImpl;
import br.ulbra.model.Usuario;
import br.ulbra.service.UsuarioService;
import java.util.List;

/**
 *
 * @author laysl
 */
public class UsuarioController {
    private UsuarioService service;
    
    public UsuarioController(){
        this.service = new UsuarioService(new UsuarioDAOImpl());
    }
    
    public String salvar(String nome, String email, String senha){
        
        try {
            Usuario usuario = new Usuario();
            usuario.setNome(nome);
            usuario.setEmail(email);
            usuario.setSenha(senha);
            
            service.salvar(usuario);
            return "Usuario cadastrado com sucesso";
        } catch (Exception e){
            return "Erro " + e.getMessage();
        } 
    }
    public List<Usuario> listar(){
        return service.listar();
    }
    public String atualizar(Long id, String nome, String email, String senha){
        
        try {
            Usuario usuario = new Usuario(id, nome, email, senha);
            service.atualizar(usuario);
            return"Atualizado com sucesso";
            
        } catch (Exception e){
            return "Erro: " + e.getMessage();
        }
    }
    public String excluir(Long id) {
        try {
            service.excluir(id);
            return "Deletado com sucesso";

        } catch (Exception e) {
            return "Erro: " + e.getMessage();
        }
    }
    
    public Usuario buscarPorNome(String nome) {
        return service.buscarPorNome(nome);
    }
    
}
