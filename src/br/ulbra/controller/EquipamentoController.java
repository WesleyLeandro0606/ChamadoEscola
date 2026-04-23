/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.ulbra.controller;

import br.ulbra.dao.EquipamentoDAOImpl;
import br.ulbra.model.Equipamento;
import br.ulbra.service.EquipamentoService;
import java.util.List;

/**
 *
 * @author laysl
 */
public class EquipamentoController {
    private EquipamentoService service;
    
    public EquipamentoController(){
        this.service = new EquipamentoService(new EquipamentoDAOImpl());
    }
    
    public String salvar(String tag_patrimonio, String sala){
        
        try {
            Equipamento equipamento = new Equipamento();
            equipamento.setTag_patrimonio(tag_patrimonio);
            equipamento.setSala(sala);
            
            service.salvar(equipamento);
            return "Equipamento cadastrado com sucesso";
        } catch (Exception e){
            return "Erro " + e.getMessage();
        } 
    }
    public List<Equipamento> listar(){
        return service.listar();
    }
    public String atualizar(Long id_equipamento, String tag_patrimonio, String sala){
        
        try {
            Equipamento equipamento = new Equipamento(id_equipamento, tag_patrimonio, sala);
            service.atualizar(equipamento);
            return"Atualizado com sucesso";
            
        } catch (Exception e){
            return "Erro: " + e.getMessage();
        }
    }
    
    public String excluir(Long id_equipamento) {
        try {
            service.excluir(id_equipamento);
            return "Deletado com sucesso";

        } catch (Exception e) {
            return "Erro: " + e.getMessage();
        }
    }
}
