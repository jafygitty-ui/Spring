package com.example.demo;

public class SwimCoach implements Coach{
	
	public SwimCoach() {
		System.out.println("In default Constructor Of Swim Coach");
		
		
	}
	
	@Override
	public String getDailyWorkout() {
		
		
		
		return "5K";
	}
	
	
	
	

}
