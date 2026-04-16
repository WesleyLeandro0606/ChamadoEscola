package br.ulbra.controller;

import br.ulbra.dao.ChamadoDAOImpl;
import br.ulbra.model.Chamado;
import br.ulbra.service.ChamadoService;
import java.util.List;

public class ChamadoController {

    private ChamadoService service;

    public ChamadoController() {
        this.service = new ChamadoService(new ChamadoDAOImpl());
    }

    public String salvar(String solicitante, String sala, String equipamentoTag,
            String problemaRelato, String diagnosticoTecnico,
            String prioridade, String status, String data_abertura) {

        try {
            Chamado chamado = new Chamado();

            chamado.setSolicitante(solicitante);
            chamado.setSala(sala);
            chamado.setEquipamentoTag(equipamentoTag);
            chamado.setProblemaRelato(problemaRelato);
            chamado.setDiagnosticoTecnico(diagnosticoTecnico);
            chamado.setPrioridade(prioridade);
            chamado.setStatus(status);
            chamado.setDataAbertura(data_abertura);

            service.salvar(chamado);

            return "Chamado salvo com sucesso.";

        } catch (Exception e) {
            return "Erro: " + e.getMessage();
        }
    }

    public List<Chamado> listar() {
        return service.listar();
    }

    public String atualizar(Long id, String solicitante, String sala,
            String equipamentoTag, String problemaRelato,
            String diagnosticoTecnico, String prioridade,
            String status, String data_abertura) {

        try {
            Chamado chamado = new Chamado();

            chamado.setId(id);
            chamado.setSolicitante(solicitante);
            chamado.setSala(sala);
            chamado.setEquipamentoTag(equipamentoTag);
            chamado.setProblemaRelato(problemaRelato);
            chamado.setDiagnosticoTecnico(diagnosticoTecnico);
            chamado.setPrioridade(prioridade);
            chamado.setStatus(status);
            chamado.setDataAbertura(data_abertura);

            service.atualizar(chamado);

            return "Atualizado com sucesso";

        } catch (Exception e) {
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

    public Chamado buscar(Long id) {
        return service.buscarPorId(id);
    }
}