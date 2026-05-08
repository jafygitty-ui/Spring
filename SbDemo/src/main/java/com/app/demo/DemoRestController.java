package com.app.demo;

import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class DemoRestController {

	@Value("${trainer.name}")
	private String trainerName;
	@Value("${trainer.course}")
	private String trainerCourse;
	
	@GetMapping("/time")
	public String getTime()
	{
		return LocalTime.now().toString();
	}
	@GetMapping("/info")
	public String getInfo() {
		return "Your Name:"+ trainerName+" Your Course:"+ trainerCourse;
		
		
		
		
	}
	
	
	
	
	
	
	
	
}
