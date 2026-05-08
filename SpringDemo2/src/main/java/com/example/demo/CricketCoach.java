package com.example.demo;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

public class CricketCoach implements Coach {
//   @Component("crk")
//   @Scope("prototype")
	public CricketCoach() {
		System.out.println(getClass().getSimpleName());
	}
	
	@Override
	public String getDailyWorkout() {
		return "Practice Bowling for 10 mins";
					}
	
}
