package com.springboot.first_app1;

public class Student {
	private String First_name;
	private String Last_name;
	public Student(String First_name,String Last_name) {
		super();
		this.First_name=First_name;
		this.Last_name=Last_name;
		
		
		
	}
//	@Override
//	public String toString() {
//		return "Student [First_name=" + First_name + ", Last_name=" + Last_name + "]";
//	} 
	
	public String getFirst_name() {
		return First_name;
	}
	public void setFirst_name(String first_name) {
		First_name = first_name;
	}
	public String getLast_name() {
		return Last_name;
	}
	public void setLast_name(String last_name) {
		Last_name = last_name;
	}

}
