package com.example.Details;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Laptop {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;
private String name;
private String descrption;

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

public String getDescrption() {
	return descrption;
}

public void setDescrption(String descrption) {
	this.descrption = descrption;
}

private Laptop(int id, String name, String descrption) {
	super();
	this.id = id;
	this.name = name;
	this.descrption = descrption;
}

public Laptop() {
	
}

}
