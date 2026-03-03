package com.himani.entities;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
@Entity
@Table(name="cars")

public class Car {
private String carid;
private String modelnm;
private String company;
private float price;

public Car() {}

public String getCarid() {
	return carid;
}

public void setCarid(String carid) {
	this.carid = carid;
}

public String getModelnm() {
	return modelnm;
}

public void setModelnm(String modelnm) {
	this.modelnm = modelnm;
}

public String getCompany() {
	return company;
}

public void setCompany(String company) {
	this.company = company;
}

public float getPrice() {
	return price;
}

public void setPrice(float price) {
	this.price = price;
}
}


