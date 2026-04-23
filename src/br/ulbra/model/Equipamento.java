/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.ulbra.model;

/**
 *
 * @author laysl
 */
public class Equipamento {
    
     private Long id_equipamento;
    private String tag_patrimonio;
    private String sala;
    
    public Equipamento() { 
}
    public Equipamento(Long id_equipamento, String tag_patrimonio, String sala){
        this.id_equipamento = id_equipamento;
        this.tag_patrimonio = tag_patrimonio;
        this.sala = sala;
    }

    public Long getId_equipamento() {
        return id_equipamento;
    }

    public void setId_equipamento(Long id_equipamento) {
        this.id_equipamento = id_equipamento;
    }

    public String getTag_patrimonio() {
        return tag_patrimonio;
    }

    public void setTag_patrimonio(String tag_patrimonio) {
        this.tag_patrimonio = tag_patrimonio;
    }

    public String getSala() {
        return sala;
    }

    public void setSala(String sala) {
        this.sala = sala;
    }
    
}
