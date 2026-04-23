/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.ulbra.service;

import br.ulbra.dao.UsuarioDAO;
import br.ulbra.model.Usuario;
import java.util.List;

/**
 *
 * @author laysl
 */
public class UsuarioService {
    private UsuarioDAO dao;
    
    public UsuarioService(UsuarioDAO dao){
        this.dao = dao;
    }
    public void salvar (Usuario usuario){
        if(usuario.getNome() == null || usuario.getNome().isEmpty()){
            throw new RuntimeException("Nome obrigatório");
        }
    if (usuario.getEmail() == null || !usuario.getEmail().contains("@")){
        throw new RuntimeException("Email inválido");  
      }
    if (usuario.getSenha() == null || usuario.getSenha().isEmpty()){
        throw new RuntimeException("Senha inválida");
    }
    dao.salvar(usuario);
}
    public List<Usuario> listar(){
        return dao.listar();
    }
    public void atualizar (Usuario usuario){
        dao.atualizar(usuario);
    }
    public void excluir(Long id){
        dao.excluir(id);
    }
    public Usuario buscarPorNome(String nome){
        return dao.buscarPorNome(nome);
    }
}