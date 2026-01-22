package entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="facility")
public class Facility {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	
	private String name;
	
	@ManyToMany(mappedBy = "facilities")
	private List<PG> pgs = new ArrayList<>();
	
	public Facility() {
		// TODO Auto-generated constructor stub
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

	public List<PG> getPgs() {
		return pgs;
	}

	public void setPgs(List<PG> pgs) {
		this.pgs = pgs;
	}

	public Facility(int id, String name, List<PG> pgs) {
		super();
		this.id = id;
		this.name = name;
		this.pgs = pgs;
	}
	
	
}
