package com.app.SBdemo;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserRestController {
@GetMapping("/getUser")
public String getUser() {
	return "GET USER WAS CALLED";
	
}
@PostMapping("/postUser")
public String postUser() {
	return "POST USER WAS CALLED";
	
}
@PutMapping("/putUser")
public String putUser() {
	return "PUT USER WAS CALLED";
	
}
@DeleteMapping("/deleteUser")
public String deleteUser() {
	return "DELETE USER WAS CALLED";
	
}
}
