package org.example.hospital.entities;

import javax.persistence.*;

@Entity
@Table(name = "domicilio")
public class Domicilio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_domicilio")
    private int idDomicilio;

    @Column(name = "calle", length = 100, nullable = false)
    private String calle;

    @Column(name = "numero")
    private int numero;

    @Column(name = "localidad", length = 100, nullable = false)
    private String localidad;

    public Domicilio() {
    }

    public Domicilio(String calle, int numero, String localidad) {
        this.calle = calle;
        this.numero = numero;
        this.localidad = localidad;
    }

    public int getIdDomicilio() {
        return idDomicilio;
    }

    @Column(name = "id_persona")
    private int idPersona;

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    @Override
    public String toString() {
        return "Domicilio{" +
                "idDomicilio=" + idDomicilio +
                ", calle='" + calle + '\'' +
                ", numero=" + numero +
                ", localidad='" + localidad + '\'' +
                '}';
    }
}