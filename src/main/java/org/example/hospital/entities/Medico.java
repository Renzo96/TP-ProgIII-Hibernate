package org.example.hospital.entities;

import javax.persistence.*;

@Entity
@DiscriminatorValue("MEDICO")
public class Medico extends Persona{

    @Column(name = "matricula", unique = true)
    private Integer matricula;

    @Column(name = "celular")
    private long celular;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_especialidad")
    private Especialidad especialidad;

    public Medico() {
    }

    public Medico(String nombre, String apellido, long dni, Domicilio domicilio, Integer matricula, long celular, Especialidad especialidad) {
        super(nombre, apellido, dni, domicilio);
        this.matricula = matricula;
        this.celular = celular;
        this.especialidad = especialidad;
    }

    public Integer getMatricula() {
        return matricula;
    }

    public void setMatricula(Integer matricula) {
        this.matricula = matricula;
    }

    public long getCelular() {
        return celular;
    }

    public void setCelular(long celular) {
        this.celular = celular;
    }

    public Especialidad getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(Especialidad especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public String toString() {
        return "Medico{" +
                "matricula=" + matricula +
                ", celular=" + celular +
                ", especialidad=" + especialidad +
                '}';
    }
}
