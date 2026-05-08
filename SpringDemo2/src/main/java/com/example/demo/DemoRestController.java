package com.example.demo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.*;
@RestController
@RequestMapping("/api")
public class DemoRestController {

@Autowired
@Qualifier("CricketCoach")
Coach theCoach;

	

	public DemoRestController() {

		System.out.println("In default RestConst");

	}

	

	//@Autowired
	public DemoRestController(/* @Qualifier("SwinCoach") */ Coach thecoach) {
		super();
		System.out.println("In Parameterized RestConst");
		this.theCoach = thecoach;

	}



//	public Coach getThecoach() {

//		return thecoach;

//	}



	@Autowired
	public void setThecoach(/* @Qualifier("TennisCoach") */ Coach thecoach) {
	System.out.println("In Setter");
    this.theCoach = thecoach;

	}

	

	//http://localhost:8080/api/workout

	@GetMapping("/workout")
	public String dailyworkout() {

		return theCoach.getDailyWorkout();

	}



}


