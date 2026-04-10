package models;

public class UsuarioModel {

    private String id;
    private String nome;
    private String email;
    private boolean anonimo;
    private TipoUsuarioModel tipo;

    public UsuarioModel(String id, String nome, String email, boolean anonimo, TipoUsuarioModel tipo) {
        this.id = id;
        this.nome = anonimo ? "Anônimo" : nome;
        this.email = anonimo ? null : email;
        this.anonimo = anonimo;
        this.tipo = tipo;
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public boolean isAnonimo() {
        return anonimo;
    }

    public TipoUsuarioModel getTipo() {
        return tipo;
    }

    @Override
    public String toString() {
        if (anonimo) return "[Cidadão Anônimo]";
        return nome + " (" + tipo.getDescricao() + ")";
    }
}