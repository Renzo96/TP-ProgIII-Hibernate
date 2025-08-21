package org.example.hospital.entities;

import javax.persistence.*;

@Entity
@DiscriminatorValue("PACIENTE")
public class Paciente extends Persona{
    @Column(name = "nro_socio", unique = true)
    private Integer nroSocio;

    @OneToOne(mappedBy = "paciente", cascade = CascadeType.ALL)
    private HistoriaClinica historiaClinica;

    public Paciente() {
    }

    public Paciente(String nombre, String apellido, long dni, Domicilio domicilio, Integer nroSocio) {
        super(nombre, apellido, dni, domicilio);
        this.nroSocio = nroSocio;
    }

    public Integer getNroSocio() {
        return nroSocio;
    }

    public void setNroSocio(Integer nroSocio) {
        this.nroSocio = nroSocio;
    }

    public HistoriaClinica getHistoriaClinica() {
        return historiaClinica;
    }

    public void setHistoriaClinica(HistoriaClinica historiaClinica) {
        this.historiaClinica = historiaClinica;
        historiaClinica.setPaciente(this);
    }

}
