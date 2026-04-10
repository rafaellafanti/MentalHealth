package models;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SolicitacaoModel {

    private int protocolo;
    private CategoriaModel categoria;
    private String descricao;
    private String localizacao;
    private boolean anonimo;

    private PrioridadeModel prioridade;
    private StatusModel status;
    private LocalDate prazo;

    private List<HistoricoStatusModel> historico = new ArrayList<>();

    public SolicitacaoModel(int protocolo, CategoriaModel categoria, String descricao, String localizacao, boolean anonimo, PrioridadeModel prioridade) {

        if (descricao == null || descricao.isEmpty()) {
            descricao = "Sem descrição";
        }

        this.protocolo = protocolo;
        this.categoria = categoria;
        this.descricao = descricao;
        this.localizacao = localizacao;
        this.anonimo = anonimo;
        this.prioridade = prioridade;
        this.status = StatusModel.ABERTO;

        this.prazo = LocalDate.now().plusDays(prioridade.getSlaDias());
    }

    public int getProtocolo() {
        return protocolo;
    }

    public String getDescricao() {
        return descricao;
    }

    public StatusModel getStatus() {
        return status;
    }

    public CategoriaModel getCategoria() {
        return categoria;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public PrioridadeModel getPrioridade() {
        return prioridade;
    }

    public LocalDate getPrazo() {
        return prazo;
    }

    public List<HistoricoStatusModel> getHistorico() {
        return historico;
    }

    public void setStatus(StatusModel status) {
        this.status = status;
    }

    public void addHistorico(HistoricoStatusModel h) {
        historico.add(h);
    }
}