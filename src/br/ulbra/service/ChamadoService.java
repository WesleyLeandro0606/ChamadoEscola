/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.ulbra.service;
import br.ulbra.dao.ChamadoDAOImpl;
import br.ulbra.model.Chamado;
import java.util.List;
/**
 *
 * @author laysl
 */
public class ChamadoService {
    private ChamadoDAOImpl dao;

    public ChamadoService(ChamadoDAOImpl dao) {
        this.dao = dao;
    }

    public void salvar( Chamado chamado) {

        if (chamado.getSolicitante() == null || chamado.getSolicitante().isEmpty()) {
            throw new RuntimeException("Solicitante obrigatório");
        }

        if (chamado.getProblemaRelato() == null || chamado.getProblemaRelato().isEmpty()) {
            throw new RuntimeException("Problema obrigatório");
        }
        
        if (chamado.getSala() == null || chamado.getSala().isEmpty()){
            throw new RuntimeException("Sala obrigatório");
        }
        
         if (chamado.getEquipamentoTag() == null || chamado.getEquipamentoTag().isEmpty()){
            throw new RuntimeException("Equipamento obrigatório");
        }
         
          if (chamado.getDiagnosticoTecnico() == null || chamado.getDiagnosticoTecnico().isEmpty()){
            throw new RuntimeException("Diagnóstico obrigatório");
        }
          
           if (chamado.getPrioridade() == null || chamado.getPrioridade().isEmpty()){
            throw new RuntimeException("Prioridade obrigatório");
        }
           
            if (chamado.getStatus() == null || chamado.getStatus().isEmpty()){
            throw new RuntimeException("Status obrigatório");
        }
            
             if (chamado.getDataAbertura() == null) {
            throw new RuntimeException("Data obrigatório");
        }

        dao.salvar(chamado);
    }

    public List<Chamado> listar() {
        return dao.listar();
    }

    public void atualizar(Chamado chamado) {
        dao.atualizar(chamado);
    }

    public void excluir(Long id) {
        dao.excluir  (id);
    }


    public Chamado buscarPorId(Long id) {
        return dao.buscarPorId(id);
    }
}
    

