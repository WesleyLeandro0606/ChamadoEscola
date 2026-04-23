/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.ulbra.dao;

import br.ulbra.model.Equipamento;
import br.ulbra.model.Usuario;
import java.util.List;

/**
 *
 * @author laysl
 */
public interface EquipamentoDAO {
    void salvar (Equipamento equipamento);
    List<Equipamento>listar();
    Equipamento buscarPorId(Long id_equipamento);
    void atualizar(Equipamento equipamento);
    void excluir(Long id_equipamento);
    
}
