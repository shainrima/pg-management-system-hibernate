package dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import entity.Facility;
import entity.PG;
import util.HibernateUtil;

public class PGDAO {

	public static boolean isPGExists(String name, String address) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		String hql = "from PG where name = :name and address = :address";
		
		List<PG> list = session.createQuery(hql, PG.class).setParameter("name", name).setParameter("address", address).list();
		
		session.close();
		
		return !list.isEmpty();
	}
	
	public static boolean addPG(PG pg) {
		if(pg.getName() == null || pg.getName().isEmpty()) {
			System.out.println("PG name cannot be empty");
			return false;
		}
		
		if(isPGExists(pg.getName(), pg.getAddress())) {
			System.out.println("PG already exists!");
			return false;
		}
		
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction tx = session.beginTransaction();
		
		session.persist(pg);
		tx.commit();
		session.close();
		
		return true;		
	}
	
	public List<PG> getAllPGs() {
		Session session = HibernateUtil.getSessionFactory().openSession();
		
		List<PG> list = session.createQuery("from PG", PG.class).list();
		session.close();
		
		return list;
	}
	
	public void updatePG(PG pg) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction tx = session.beginTransaction();
		
		session.merge(pg);
		tx.commit();
		session.close();
	}
	
	public void deletePG(int pgId) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction tx = session.beginTransaction();
		
		String hql = "from PG where id =:pgId";
		
		PG pg = session.createQuery(hql, PG.class).setParameter("pgId", pgId).uniqueResult();
		
		if(pg!=null) {
			session.remove(pg);
			System.out.println("PG removed successfully");
		}
		else {
			System.out.println("PG not found");
		}
		tx.commit();
		session.close();
	}
	
	public boolean addFacilityToPG(int pgId, Facility facility) {
	    Session session = HibernateUtil.getSessionFactory().openSession();
	    Transaction tx = session.beginTransaction();

	    PG pg = session.get(PG.class, pgId);
	    if (pg == null) {
	        System.out.println("PG not found");
	        session.close();
	        return false;
	    }

	    pg.getFacilities().add(facility); // add to list
	    session.merge(pg); // persist the change

	    tx.commit();
	    session.close();

	    System.out.println("Facility added to PG successfully.");
	    return true;
	}
	
	public PG getPGWithFacilities(int pgId) {
	    Session session = HibernateUtil.getSessionFactory().openSession();

	    PG pg = session.get(PG.class, pgId);

	    if (pg != null) {
	        pg.getFacilities().size(); // 👈 forces loading
	    }

	    session.close();
	    return pg;
	}


}
