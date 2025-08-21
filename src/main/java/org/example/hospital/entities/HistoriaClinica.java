package org.example.hospital.entities;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "historia_clinica")
public class HistoriaClinica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_historia_clinica")
    private int idHistoriaClinica;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_paciente", nullable = false)
    private Paciente paciente;

    @Column(name = "numero", nullable = false)
    private int numero;

    @Column(name = "fecha_alta", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date fechaAlta;

    @OneToMany(mappedBy = "historiaClinica", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DetalleHistoriaClinica> detalles = new ArrayList<>();

    // Constructor vacío (obligatorio para Hibernate)
    public HistoriaClinica() {}

    // Constructor sin id (Hibernate lo genera)
    public HistoriaClinica(Paciente paciente, int numero, Date fechaAlta) {
        this.paciente = paciente;
        this.numero = numero;
        this.fechaAlta = fechaAlta;
    }

    // Getters y Setters

    public int getIdHistoriaClinica() {
        return idHistoriaClinica;
    }

    public void setIdHistoriaClinica(int idHistoriaClinica) {
        this.idHistoriaClinica = idHistoriaClinica;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public Date getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(Date fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public List<DetalleHistoriaClinica> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetalleHistoriaClinica> detalles) {
        this.detalles = detalles;
    }

    // Métodos auxiliares
    public void addDetalle(DetalleHistoriaClinica detalle) {
        detalles.add(detalle);
        detalle.setHistoriaClinica(this);
    }

    public void removeDetalle(DetalleHistoriaClinica detalle) {
        detalles.remove(detalle);
        detalle.setHistoriaClinica(null);
    }

    // toString para depuración
    @Override
    public String toString() {
        return "HistoriaClinica{" +
                "idHistoriaClinica=" + idHistoriaClinica +
                ", paciente=" + paciente.getNombre() + " " + paciente.getApellido() +
                ", numero=" + numero +
                ", fechaAlta=" + fechaAlta +
                ", detalles=" + detalles.size() +
                '}';
    }
}