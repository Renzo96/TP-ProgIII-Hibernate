package org.example.hospital.entities;

import javax.persistence.*;

@Entity
@DiscriminatorValue("EMPLEADO")
public class Empleado extends Persona {

    @Column(name = "nro_legajo", unique = true) // ❌ Quitamos nullable = false
    private Integer nroLegajo;

    @Column(name = "sueldo") // ❌ Quitamos nullable = false
    private Double sueldo;

    public Empleado() {}

    public Empleado(String nombre, String apellido, long dni, Domicilio domicilio, Integer nroLegajo, Double sueldo) {
        super(nombre, apellido, dni, domicilio);
        this.nroLegajo = nroLegajo;
        this.sueldo = sueldo;
    }

    // Getters y Setters
    public Integer getNroLegajo() { return nroLegajo; }
    public void setNroLegajo(Integer nroLegajo) { this.nroLegajo = nroLegajo; }

    public Double getSueldo() { return sueldo; }
    public void setSueldo(Double sueldo) { this.sueldo = sueldo; }

    @Override
    public String toString() {
        return "Empleado{" +
                "idPersona=" + getIdPersona() +
                ", nombre='" + getNombre() + '\'' +
                ", apellido='" + getApellido() + '\'' +
                ", dni=" + getDni() +
                ", nroLegajo=" + nroLegajo +
                ", sueldo=" + sueldo +
                '}';
    }
}