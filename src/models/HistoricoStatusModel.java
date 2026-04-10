package models;

import java.time.LocalDateTime;

public class HistoricoStatusModel {

    private String status;
    private String comentario;
    private UsuarioModel responsavel;
    private LocalDateTime data;

    public HistoricoStatusModel(String status, String comentario, UsuarioModel responsavel) {
        this.status = status;
        this.comentario = comentario;
        this.responsavel = responsavel;
        this.data = LocalDateTime.now();
    }

    public String toString() {
        return data + " | " + status + " | " + comentario + " | " + responsavel;
    }
}
