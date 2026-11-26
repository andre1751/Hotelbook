package usfq.bdd.demo.Models;

public class Recurso {
    public Integer id;
    public String nombre;
    public String descripcion;
    public String tipo; // SALA, EQUIPO, OTRO
    public Integer capacidad;
    public Boolean disponible;

    public Recurso() {}

    public Recurso(Integer id, String nombre, String descripcion, String tipo,
                   Integer capacidad, Boolean disponible) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.tipo = tipo;
        this.capacidad = capacidad;
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        return "Recurso{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", tipo='" + tipo + '\'' +
                ", capacidad=" + capacidad +
                ", disponible=" + disponible +
                '}';
    }
}
