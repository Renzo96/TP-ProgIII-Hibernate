package org.example.hospital.entities;


import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "detalle_historia_clinica")
public class DetalleHistoriaClinica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idDetalleHC;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idHistoriaClinica")
    private HistoriaClinica historiaClinica;

    @Column(name = "fecha_atencion", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date fechaAtencion;

    @Column(name = "sintomas", nullable = false, length = 500)
    private String sintomas;

    @Column(name = "diagnostico", nullable = false, length = 500)
    private String diagnostico;

    @Column(name = "observacviones", length = 1000)
    private String observaciones;

    public DetalleHistoriaClinica() {
    }

    public DetalleHistoriaClinica(Date fechaAtencion, String sintomas, String diagnostico, String observaciones) {
        this.fechaAtencion = fechaAtencion;
        this.sintomas = sintomas;
        this.diagnostico = diagnostico;
        this.observaciones = observaciones;
    }

    public void setHistoriaClinica(HistoriaClinica historiaClinica) {
        this.historiaClinica = historiaClinica;
    }

    @Override
    public String toString() {
        return "DetalleHistoriaClinica{" +
                "fechaAtencion=" + fechaAtencion +
                ", sintomas='" + sintomas + '\'' +
                ", diagnostico='" + diagnostico + '\'' +
                ", observaciones='" + observaciones + '\'' +
                ", idDetalleHC=" + idDetalleHC +
                '}';
    }
}
