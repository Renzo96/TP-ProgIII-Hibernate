package util;

import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

public class HibernateUtil {

    private static SessionFactory sessionFactory;

    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            try {
                Configuration configuration = new Configuration().configure();

                // Agregar todas las entidades
                configuration.addAnnotatedClass(org.example.hospital.entities.Persona.class);
                configuration.addAnnotatedClass(org.example.hospital.entities.Domicilio.class);
                configuration.addAnnotatedClass(org.example.hospital.entities.Medico.class);
                configuration.addAnnotatedClass(org.example.hospital.entities.Empleado.class);
                configuration.addAnnotatedClass(org.example.hospital.entities.Paciente.class);
                configuration.addAnnotatedClass(org.example.hospital.entities.Especialidad.class);
                configuration.addAnnotatedClass(org.example.hospital.entities.HistoriaClinica.class);
                configuration.addAnnotatedClass(org.example.hospital.entities.DetalleHistoriaClinica.class);
                configuration.addAnnotatedClass(org.example.hospital.entities.Turno.class);

                ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder()
                        .applySettings(configuration.getProperties())
                        .build();

                sessionFactory = configuration.buildSessionFactory(serviceRegistry);
            } catch (Exception e) {
                e.printStackTrace();
                throw new RuntimeException("Error al crear SessionFactory", e);
            }
        }
        return sessionFactory;
    }
}