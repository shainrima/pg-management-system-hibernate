package dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import entity.Facility;
import util.HibernateUtil;

public class FacilityDAO {

    public Facility getFacilityByName(String name) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        String hql = "from Facility where name = :name";
        Facility facility = session.createQuery(hql, Facility.class)
                                   .setParameter("name", name)
                                   .uniqueResult();
        session.close();
        return facility;
    }

    public void addFacility(String name) {
        if (name == null || name.isEmpty()) {
            System.out.println("Facility name cannot be empty");
            return;
        }

        if (getFacilityByName(name) != null) {
            System.out.println("Facility already exists");
            return;
        }

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Facility facility = new Facility();
        facility.setName(name);

        session.persist(facility);
        tx.commit();
        session.close();

        System.out.println("Facility added successfully");
    }

    public List<Facility> getAllFacilities() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Facility> facilities =
                session.createQuery("from Facility", Facility.class).list();
        session.close();
        return facilities;
    }
}
