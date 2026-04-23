/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.ulbra.service;

import br.ulbra.dao.EquipamentoDAO;
import br.ulbra.model.Equipamento;
import java.util.List;



/**
 *
 * @author laysl
 */
public class EquipamentoService {
    private EquipamentoDAO dao;
    
    public EquipamentoService(EquipamentoDAO dao){
        this.dao = dao;
    }
    public void salvar (Equipamento equipamento){
        if(equipamento.getTag_patrimonio() == null || equipamento.getTag_patrimonio().isEmpty()){
            throw new RuntimeException("Patrimônio obrigatório");
        }
    if (equipamento.getSala() == null || equipamento.getSala().trim().isEmpty()) {
    throw new RuntimeException("Sala vazia");
}
    dao.salvar(equipamento);
}
    public List<Equipamento> listar(){
        return dao.listar();
    }
    public void atualizar (Equipamento equipamento){
        dao.atualizar(equipamento);
    }
    public void excluir(Long id_equipamento){
        dao.excluir(id_equipamento);
    }
    public Equipamento buscar(long id_equipamento){
        return dao.buscarPorId(id_equipamento);
    }
    
}
