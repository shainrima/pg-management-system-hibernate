package entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "pg")

public class PG {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private String name;
	
	private String address;
	
	private String ownerName;

	
	@OneToMany(mappedBy = "pg", cascade = CascadeType.ALL)
	private List<Room> rooms = new ArrayList<>();
	
	@ManyToMany(cascade = CascadeType.ALL)
	@JoinTable(name = "pg_facilty",
	joinColumns = @JoinColumn(name = "pg_id"),
	inverseJoinColumns = @JoinColumn(name = "facility_id")
	)
	private List<Facility> facilities = new ArrayList<>();

	public List<Facility> getFacilities() {
		return facilities;
	}

	public void setFacilities(List<Facility> facilities) {
		this.facilities = facilities;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getOwnerName() {
		return ownerName;
	}

	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}

	public List<Room> getRooms() {
		return rooms;
	}

	public void setRooms(List<Room> rooms) {
		this.rooms = rooms;
	}

	public PG(int id, String name, String address, String ownerName, List<Room> rooms) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
		this.ownerName = ownerName;
		this.rooms = rooms;
	}
	
	public PG() {
		// TODO Auto-generated constructor stub
	}

	public PG(String name, String address, String ownerName, List<Room> rooms) {
		super();
		this.name = name;
		this.address = address;
		this.ownerName = ownerName;
		this.rooms = rooms;
	}
}
