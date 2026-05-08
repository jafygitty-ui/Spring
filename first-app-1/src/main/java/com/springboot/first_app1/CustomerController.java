package com.springboot.first_app1;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomerController {
	@GetMapping("/customer")
	public Customer cst() {
		return new Customer(1,"jaffrin",2000,"jaffrin");
		
	}
	@GetMapping("/customers")
   public List<Customer> csts(){
		List<Customer> ll=new ArrayList<>();
		ll.add(new Customer(1,"jaffrin",2000,"jaffrin@gmail.com"));
		ll.add(new Customer(1,"jaffrin",2000));
		ll.add(new Customer(1,"jaffrin"));
		ll.add(new Customer(1));
		return ll;
	}
	@GetMapping("/customer/{cid}/{cname}/{cyob}/{cemail}")
public Customer StudentPathVariable(@PathVariable("cid") int cid,@PathVariable("cname") String cname,@PathVariable("cyob") int cyob ,@PathVariable("cemail") String cemail) {
	
	return new Customer(cid,cname,cyob,cemail);}

@GetMapping("/customer/query")
public Customer StudentQueryParam(@RequestParam(name="cid") int cid ,@RequestParam(name="cname") String cname,@RequestParam(name="cyob") int cyob ,@RequestParam(name="cemail") String cemail) {
		return new Customer(cid,cname,cyob,cemail);
	}














}
