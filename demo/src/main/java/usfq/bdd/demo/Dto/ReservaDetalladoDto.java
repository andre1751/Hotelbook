package usfq.bdd.demo.Dto;

import java.time.LocalDate;

public class ReservaDetalladoDto {
    public Integer id;
    public LocalDate fecha_inicio;
    public LocalDate fecha_fin;
    public Integer cliente_id;
    public String cliente_nombre;
    public Integer recurso_id;
    public String estado;
    public String descripcion;

    public ReservaDetalladoDto() {}

    public ReservaDetalladoDto(Integer id, LocalDate fecha_inicio, LocalDate fecha_fin,
                               Integer cliente_id, String cliente_nombre,
                               Integer recurso_id, String estado, String descripcion) {
        this.id = id;
        this.fecha_inicio = fecha_inicio;
        this.fecha_fin = fecha_fin;
        this.cliente_id = cliente_id;
        this.cliente_nombre = cliente_nombre;
        this.recurso_id = recurso_id;
        this.estado = estado;
        this.descripcion = descripcion;
    }
}
