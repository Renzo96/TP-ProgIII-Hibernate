package org.example.hospital.entities;

import javax.persistence.*;

@Entity
@Table(name = "especialidad")
public class Especialidad {
    @Id
    @GeneratedValue(strategy = javax.persistence.GenerationType.IDENTITY)
    @Column(name = "id_especialidad")
    private int idEspecialidad;

    @Column(name = "denominacion", length = 50, nullable = false)
    private String denominacion;

    public Especialidad() {
    }

    public Especialidad(String denominacion) {
        this.denominacion = denominacion;
    }

    public int getId() {
        return idEspecialidad;
    }

    public void setId(int id) {
        this.idEspecialidad = idEspecialidad;
    }

    public String getDenominacion() {
        return denominacion;
    }

    public void setNombre(String denominacion) {
        this.denominacion = denominacion;
    }

    @Override
    public String toString() {
        return "Especialidad{" +
                "idEspecialidad=" + idEspecialidad +
                ", denominacion='" + denominacion + '\'' +
                '}';
    }
}
