package com.springboot.crudapp.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Book")
public class Book {
@Id	
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;
private String name;
private String author;
private String status;


public Book(String name,String author,String status) {
	super();
	this.name=name;
	this.author=author;
	this.status=status;
	
	
}
public Book() {}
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
public String getAuthor() {
	return author;
}
public void setAuthor(String author) {
	this.author = author;
}
public String getStatus() {
	return status;
}
public void setStatus(String status) {
	this.status = status;
}

}
