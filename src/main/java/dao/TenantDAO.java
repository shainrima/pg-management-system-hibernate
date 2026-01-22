package dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import entity.PG;
import entity.Room;
import entity.Tenant;
import util.HibernateUtil;

public class TenantDAO {
	public boolean isTenantExists(String mobile) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		
		String hql = "from Tenant where mobile = :mobile";
		List<Tenant> list = session.createQuery(hql, Tenant.class).setParameter("mobile", mobile).list();
		
		session.close();
		return !list.isEmpty();
	}
	
	public boolean addTenant(String name, String mobile, Room room) {
		if(name == null || mobile == null || name.isEmpty() || mobile.isEmpty()) {
			System.out.println("Name or mobile can't be empty");
			return false;
		}
		if(isTenantExists(mobile)) {
			System.out.println("Tenant already exists");
			return false;
		}
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction tx = session.beginTransaction();
		
		Tenant tenant = new Tenant();
		tenant.setName(name);
		tenant.setMobile(mobile);
		tenant.setRoom(room);
		
		session.persist(tenant);
		tx.commit();
		session.close();
		
		System.out.println("Tenant added successfully.");
		return true;
	}
	
	public void updateTenant(Tenant tenant) {
		if(tenant == null || tenant.getId() == 0) {
			System.out.println("Invalid tenant!");
			return;
		}
		
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction tx = session.beginTransaction();
		
		session.merge(tenant);
		
		tx.commit();
		session.close();
		
		System.out.println("Tenant updated successfully");
	}
	
	public void deleteTenant(int tenantId) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction tx = session.beginTransaction();
		
		String hql = "from Tenant where id=:tenantId";
		
		Tenant tenant = session.createQuery(hql, Tenant.class).setParameter("tenantId", tenantId).uniqueResult();
		
		if(tenant!=null) {
			session.remove(tenant);
			System.out.println("Tenant deleted successfully");
		}
		else {
			System.out.println("Tenant not found");
		}
		tx.commit();
		session.close();
	}
	
	public List<Tenant> getTenantByPG(int pgId) {
		
		String hql = "from Tenant t where t.room.pg.id = :pgId";
		Session session = HibernateUtil.getSessionFactory().openSession();
		List<Tenant> tenants = session.createQuery(hql, Tenant.class).setParameter("pgId", pgId).list();
		session.close();
		return tenants;
	}
}
