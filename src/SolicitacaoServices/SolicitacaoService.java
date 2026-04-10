package SolicitacaoServices;

import models.*;
import SolicitacaoRepositories.SolicitacaoRepository;

import java.time.LocalDate;
import java.util.List;

public class SolicitacaoService {

    private SolicitacaoRepository repo;
    private int contador = 1;

    public SolicitacaoService(SolicitacaoRepository repo) {
        this.repo = repo;
    }

    public void criar(CategoriaModel cat, String desc, String loc, boolean anon, String nome, String email, PrioridadeModel prio) {

        SolicitacaoModel s = new SolicitacaoModel(contador++, cat, desc, loc, anon, prio);

        UsuarioModel user = new UsuarioModel(
                String.valueOf(contador),
                nome,
                email,
                anon,
                TipoUsuarioModel.CIDADAO
        );

        s.addHistorico(new HistoricoStatusModel(
                "ABERTO",
                "Solicitação criada",
                user
        ));

        repo.salvar(s);
    }

    public List<SolicitacaoModel> listar() {
        return repo.listar();
    }

    public SolicitacaoModel buscar(int protocolo) {
        return repo.buscar(protocolo);
    }

    public boolean atualizar(int protocolo, StatusModel status, String comentario, String resp) {

        if (comentario == null || comentario.isEmpty()) {
            System.out.println("Comentário obrigatório!");
            return false;
        }

        SolicitacaoModel s = repo.buscar(protocolo);
        if (s == null) return false;

        s.setStatus(status);

        if (LocalDate.now().isAfter(s.getPrazo())) {
            comentario += " (ATRASADO)";
        }

        UsuarioModel gestor = new UsuarioModel(
                String.valueOf(protocolo),
                resp,
                null,
                false,
                TipoUsuarioModel.GESTOR
        );

        s.addHistorico(new HistoricoStatusModel(
                status.toString(),
                comentario,
                gestor
        ));

        return true;
    }
}