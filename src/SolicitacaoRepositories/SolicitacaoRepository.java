package SolicitacaoRepositories;

import models.SolicitacaoModel;
import java.util.*;

public class SolicitacaoRepository {

    private List<SolicitacaoModel> lista = new ArrayList<>();

    public void salvar(SolicitacaoModel s) {
        lista.add(s);
    }

    public List<SolicitacaoModel> listar() {
        return lista;
    }

    public SolicitacaoModel buscar(int protocolo) {
        for (SolicitacaoModel s : lista) {
            if (s.getProtocolo() == protocolo) {
                return s;
            }
        }
        return null;
    }

}
