package com.kodnest.manyTomany;

import java.util.List;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
@Entity
@Table
public class Club {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
  int club_id;
	@Column
  String club_name;
  @ManyToMany(mappedBy="clubs")
  List<Student1> students;
  /**
   * 
   */
  public Club() {
	super();
  }
  /**
   * @param club_id
   * @param club_name
   */
  public Club(int club_id, String club_name) {
	super();
	this.club_id = club_id;
	this.club_name = club_name;
  }
  
  public List<Student1> getStudents() {
	return students;
}
  public void setStudents(List<Student1> students) {
	this.students = students;
  }
  /**
   * @param club_name
   */
  public Club(String club_name) {
	super();
	this.club_name = club_name;
  }
  public int getClub_id() {
	return club_id;
  }
  public void setClub_id(int club_id) {
	this.club_id = club_id;
  }
  public String getClub_name() {
	return club_name;
  }
  public void setClub_name(String club_name) {
	this.club_name = club_name;
  }
  @Override
  public int hashCode() {
	return Objects.hash(club_id, club_name);
  }
  @Override
  public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (obj == null)
		return false;
	if (getClass() != obj.getClass())
		return false;
	Club other = (Club) obj;
	return club_id == other.club_id && Objects.equals(club_name, other.club_name);
  }
  @Override
  public String toString() {
	return "Club [club_id=" + club_id + ", club_name=" + club_name + "]";
  }
  
  
}
