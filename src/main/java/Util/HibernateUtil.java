package Util;

import Model.entity.CustomerEntity;
import Model.entity.DeviceIntakeEntity;
import Model.entity.PartsAllocationEntity;
import Model.entity.RepairEntity;
import Model.entity.SparepartsEntity;
import Model.entity.TechnicianEntity;
import Model.entity.UserEntity;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static final SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
            Configuration configuration = new Configuration().configure("/hibernate.cfg.xml");
            configuration.addAnnotatedClass(UserEntity.class);
            configuration.addAnnotatedClass(CustomerEntity.class);
            configuration.addAnnotatedClasses(DeviceIntakeEntity.class);
            configuration.addAnnotatedClasses(TechnicianEntity.class);
            configuration.addAnnotatedClasses(SparepartsEntity.class);
            configuration.addAnnotatedClasses(PartsAllocationEntity.class);
            configuration.addAnnotatedClasses(RepairEntity.class);
            return configuration.buildSessionFactory();
        } catch (Throwable ex) {
            System.err.println("SessionFactory creation failed: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    public static Session getSession() {
        return getSessionFactory().openSession();
    }
}