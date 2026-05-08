package com.springboot.first_app1;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {
	@GetMapping("/Student")
	public Student std() {
		return new Student("Jaffrin","Farhan");
	}
	@GetMapping("/Students")
	public List<Student> stds() {
		List<Student> stddd=new ArrayList<>();
		stddd.add(new Student("Kaushik","V"));
		stddd.add(new Student("Jaffrin","C"));
		stddd.add(new Student("Fify","C"));
		
		return stddd;
	}
	@GetMapping("/student/{First_name}/{Last_name}")
public Student StudentPathVariable(@PathVariable("First_name") String First_name,@PathVariable("Last_name") String Last_name) {
	
	return new Student(First_name,Last_name);
}
	@GetMapping("/student/query")
	public Student StudentQueryParam(@RequestParam(name="First_name") String First_name ,@RequestParam(name="Last_name") String Last_name) {
		return new Student(First_name,Last_name);
	}
}
