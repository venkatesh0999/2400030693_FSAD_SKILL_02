package com.klef.crud;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "student_table")

public class Student {
@Id //primary key =unique + not null
@Column(name = "sid")
private int id;
@Column(name="sname",length = 50,nullable = false)
private String name;
@Column(name = "sgender",length = 20,nullable = false)
private String gender;
@Column(nullable = false)
private String department;
@Column(name = "scgpa",nullable = false)
private double cgpa;
@Column(nullable = false)
private int backlogs;
@Column(name = "semail",length = 50,nullable = false,unique = true)
private String email;
@Column(length = 20,nullable = false,unique = true)
private String contact;
@Column(length = 50,nullable = false)
private String location;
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
public String getGender() {
	return gender;
}
public void setGender(String gender) {
	this.gender = gender;
} 
public String getDepartment() {
	return department;
}
public void setDepartment(String department) {
	this.department = department;
}
public double getCgpa() {
	return cgpa;
}
public void setCgpa(double cgpa) {
	this.cgpa = cgpa;
}
public int getBacklogs() {
	return backlogs;
}
public void setBacklogs(int backlogs) {
	this.backlogs = backlogs;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public String getContact() {
	return contact;
}
public void setContact(String contact) {
	this.contact = contact;
}
public String getLocation() {
	return location;
}
public void setLocation(String location) {
	this.location = location;
}
@Override
public String toString() {
	return "Student [id=" + id + ", name=" + name + ", gender=" + gender + ", department=" + department + ", cgpa="
			+ cgpa + ", backlogs=" + backlogs + ", email=" + email + ", contact=" + contact + ", location=" + location
			+ "]";
}

}
 