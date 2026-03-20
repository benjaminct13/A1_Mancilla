package com.example.demo.Model;
import java.time.LocalDateTime;

public class Auditoria {

    private Long usuarioId;
    private String accion;
    private String resultado;
    private String plataforma;
    private LocalDateTime fecha;

    public Auditoria(Long usuarioId, String accion, String resultado, String plataforma) {
        this.usuarioId = usuarioId;
        this.accion = accion;
        this.resultado = resultado;
        this.plataforma = plataforma;
        this.fecha = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "Auditoria{" +
                "usuarioId=" + usuarioId +
                ", accion='" + accion + '\'' +
                ", resultado='" + resultado + '\'' +
                ", plataforma='" + plataforma + '\'' +
                ", fecha=" + fecha +
                '}';
    }
}