package org.example.hospital.entities;

import util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            // 1. Crear domicilios
            Domicilio domMedico = new Domicilio("Calle Falsa", 123, "Springfield");
            Domicilio domPaciente = new Domicilio("Av. Siempre Viva", 456, "Capital");

            session.persist(domMedico);
            session.persist(domPaciente);

            // 2. Crear especialidad
            Especialidad cardiologia = new Especialidad("Cardiología");
            session.persist(cardiologia);

            // 3. Crear médico
            Medico medico = new Medico(
                    "Juan", "Pérez", 20123456,
                    domMedico,  // domicilio
                    1001,       // matrícula
                    3511234567L, // celular
                    cardiologia
            );
            session.persist(medico);

            // 4. Crear paciente
            Paciente paciente = new Paciente(
                    "María", "Gómez", 27234567,
                    domPaciente, // domicilio
                    5001         // nroSocio
            );
            session.persist(paciente);

            // 5. Crear historia clínica (relacionada con el paciente)
            HistoriaClinica hc = new HistoriaClinica(paciente, 1001, new Date()); // número y fechaAlta
            paciente.setHistoriaClinica(hc); // mantener consistencia

            session.persist(hc); // se guarda por cascada si usas cascade, pero lo hacemos explícito

            // 6. Agregar un detalle a la historia clínica
            DetalleHistoriaClinica detalle = new DetalleHistoriaClinica(
                    new Date(),
                    "Dolor en el pecho",
                    "Posible angina",
                    "Monitorear presión arterial"
            );
            detalle.setHistoriaClinica(hc);
            hc.addDetalle(detalle); // método auxiliar

            session.persist(detalle);

            // 7. Crear un turno
            Turno turno = new Turno(
                    new Date(),     // fecha
                    10,             // hora
                    30,             // minutos
                    medico,         // médico
                    paciente        // paciente
            );
            session.persist(turno);

            // 8. Confirmar transacción
            transaction.commit();

            System.out.println("✅ Todas las entidades fueron creadas y guardadas con éxito.");
            System.out.println("Paciente: " + paciente);
            System.out.println("Médico: " + medico);
            System.out.println("Turno: " + turno);
            System.out.println("Historia Clínica: " + hc);
            System.out.println("Detalle: " + detalle);

        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }

        // Cerrar la fábrica de sesiones (normalmente al final de la app)
        // HibernateUtil.getSessionFactory().close();
    }
}