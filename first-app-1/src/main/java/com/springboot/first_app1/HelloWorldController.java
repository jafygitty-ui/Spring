package com.springboot.first_app1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController {
	@GetMapping("/hello")
	public String HelloWorld() {
		return "HEllOWORLD";
	} 

}
