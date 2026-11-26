package usfq.bdd.demo.Models;

import java.time.LocalDate;

public class Reserva {
    public Integer id;
    public LocalDate fecha_inicio;
    public LocalDate fecha_fin;
    public Integer cliente_id;
    public Integer recurso_id;
    public String estado; // PENDIENTE, CONFIRMADA, CANCELADA
    public String descripcion;

    public Reserva() {}

    public Reserva(Integer id, LocalDate fecha_inicio, LocalDate fecha_fin,
                   Integer cliente_id, Integer recurso_id, String estado, String descripcion) {
        this.id = id;
        this.fecha_inicio = fecha_inicio;
        this.fecha_fin = fecha_fin;
        this.cliente_id = cliente_id;
        this.recurso_id = recurso_id;
        this.estado = estado;
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return "Reserva{" +
                "id=" + id +
                ", fecha_inicio=" + fecha_inicio +
                ", fecha_fin=" + fecha_fin +
                ", cliente_id=" + cliente_id +
                ", recurso_id=" + recurso_id +
                ", estado='" + estado + '\'' +
                ", descripcion='" + descripcion + '\'' +
                '}';
    }
}
