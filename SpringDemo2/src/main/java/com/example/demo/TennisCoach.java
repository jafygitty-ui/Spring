package com.example.demo;

public class TennisCoach implements Coach {
	public TennisCoach() {
		
		System.out.println("IN DEFAULT CONSTRUCTOR OF TENNIS COACH");
		
	}
	@Override
	public String getDailyWorkout() {
		return "10K";
	}

}
