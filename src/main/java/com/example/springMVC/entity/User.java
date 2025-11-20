package com.example.springMVC.entity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class User {
@Id 
@GeneratedValue (strategy = GenerationType.IDENTITY)
private int id;
private String username;
private String password;
private String dob;
private String city;
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
@Column(unique = true, nullable = false)
public String getUsername() {
	return username;
}
public void setUsername(String username) {
	this.username = username;
}
public String getPassword() {
	return password;
}
public void setPassword(String password) {
	this.password = password;
}
public String getDob() {
	return dob;
}
public void setDob(String dob) {
	this.dob = dob;
}
public String getCity() {
	return city;
}
public void setCity(String city) {
	this.city = city;
}
@Override
public String toString() {
	return "User [id=" + id + ", username=" + username + ", password=" + password + ", dob=" + dob + ", city=" + city
			+ "]";
}

}
