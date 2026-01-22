package dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import entity.PG;
import entity.Room;
import util.HibernateUtil;

public class RoomDAO {

	public boolean isRoomExists(String roomNumber,  PG pg) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		
		String hql = "from Room where roomNumber = :roomNumber and pg =:pg";
		List<Room> list = session.createQuery(hql, Room.class).setParameter("roomNumber", roomNumber).setParameter("pg", pg).list();
		
		session.close();
		return !list.isEmpty();
	}
	
	public boolean addRoom(String roomNumber, PG pg, int capacity) {
		if(roomNumber == null || roomNumber.isEmpty()) {
			System.out.println("Room Number cannot be empty!");
			return false;
		}
		if(isRoomExists(roomNumber, pg)) {
			System.out.println("Room already exists");
			return false;
		}
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction tx = session.beginTransaction();
		
		Room room = new Room();
		room.setRoomNumber(roomNumber);
		room.setCapacity(capacity);
		room.setPg(pg);
		
		session.persist(room);
		tx.commit();
		session.close();
		
		System.out.println("Room added successfully.");
		return true;
	}
	
	public void updateRoom(Room room) {
		if(room == null || room.getId() == 0) {
			System.out.println("Invalid room!");
			return;
		}
		
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction tx = session.beginTransaction();
		
		session.merge(room);
		
		tx.commit();
		session.close();
		
		System.out.println("Room updated successfully");
	}
	
	public void deleteRoom(String roomNumber, PG pg) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction tx = session.beginTransaction();
		
		String hql = "from Room where roomNumber =:roomNumber and pg =:pg";
		
		Room room = session.createQuery(hql, Room.class).setParameter("roomNumber", roomNumber).setParameter("pg", pg).uniqueResult();
		
		if(room!=null) {
			session.remove(room);
			System.out.println("Room deleted successfully");
		}
		else {
			System.out.println("Room not found");
		}
		tx.commit();
		session.close();
	}
	
	public List<Room> getRoomByPG(int pgId) {
		
		String hql = "from Room where pg.id = :pgId";
		Session session = HibernateUtil.getSessionFactory().openSession();
		List<Room> rooms = session.createQuery(hql, Room.class).setParameter("pgId", pgId).list();
		session.close();
		return rooms;
	}
}
