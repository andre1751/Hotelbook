package usfq.bdd.demo.Dto;

import java.time.LocalDate;

public class ReservaRequestDto {
    public LocalDate fecha_inicio;
    public LocalDate fecha_fin;
    public Integer cliente_id;
    public Integer recurso_id;
    public String descripcion;

    public ReservaRequestDto() {}

    public ReservaRequestDto(LocalDate fecha_inicio, LocalDate fecha_fin,
                             Integer cliente_id, Integer recurso_id, String descripcion) {
        this.fecha_inicio = fecha_inicio;
        this.fecha_fin = fecha_fin;
        this.cliente_id = cliente_id;
        this.recurso_id = recurso_id;
        this.descripcion = descripcion;
    }
}
