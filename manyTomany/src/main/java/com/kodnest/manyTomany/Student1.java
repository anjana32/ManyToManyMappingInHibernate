package com.kodnest.manyTomany;

import java.util.List;
import java.util.Objects;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
@Entity
@Table
public class Student1 {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
    @Column
	String name;
    @Column
	String email;
	
    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(name="student_club", joinColumns = @JoinColumn(name="id"),inverseJoinColumns = @JoinColumn(name="club_id"))
	List<Club> clubs;
	
	public List<Club> getClubs() {
		return clubs;
	}
	public void setClubs(List<Club> clubs) {
		this.clubs = clubs;
	}
	/**  
	 * 
	 */
	public Student1() {
		super();
	}
	/**
	 * @param id
	 * @param name
	 * @param email
	 */
	public Student1(int id, String name, String email) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
	}
	/**
	 * @param name
	 * @param email
	 */
	public Student1(String name, String email) {
		super();
		this.name = name;
		this.email = email;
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
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	@Override
	public int hashCode() {
		return Objects.hash(email, id, name);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student1 other = (Student1) obj;
		return Objects.equals(email, other.email) && id == other.id && Objects.equals(name, other.name);
	}
	@Override
	public String toString() {
		return "Student1 [id=" + id + ", name=" + name + ", email=" + email + "]";
	}
	
	
}
