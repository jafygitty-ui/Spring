package com.app.demo;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.app.demo.model.request.UpdateUserRequestModel;
import com.app.demo.model.request.UserDetailsRequestModel;
import com.app.demo.model.response.UserRest;

import jakarta.validation.Valid;
@RequestMapping("/users")
@RestController
public class UserRestController {
       Map<String,UserRest> users;
	
	@GetMapping("/{userid}")
	public String GetUser(@PathVariable String userid) {
		
		return "get user with user_id"+userid;
		
		
	}
	@GetMapping
	public String pglt(@RequestParam(value="a",required=false,defaultValue="10") int a,@RequestParam(value="b") int b) {
		return "page:"+a+" Limit:"+b;
		
		
	}
//	@GetMapping(path="/user/{userid}",produces= {MediaType.APPLICATION_XML_VALUE,MediaType.APPLICATION_JSON_VALUE})
//	public UserRest getUser1(@PathVariable String userid) {
//		UserRest returnValue=new UserRest();
//		returnValue.setFirstName("JAFFRIN");
//		returnValue.setLastName("FARHAN C");
//		returnValue.setEmail("Jaffrin2110@gmail.com");
//		returnValue.setUserId(userid);
//		return returnValue;
//		
//	}
//	@GetMapping(path="/user/{userid}",produces= {MediaType.APPLICATION_XML_VALUE,MediaType.APPLICATION_JSON_VALUE})
//	public ResponseEntity<UserRest> getUser1(@PathVariable String userid) {
//		UserRest returnValue=new UserRest();
//		returnValue.setFirstName("JAFFRIN");
//		returnValue.setLastName("FARHAN C");
//		returnValue.setEmail("Jaffrin2110@gmail.com");
//		return new ResponseEntity(returnValue,HttpStatus.CREATED);
//	}
@PostMapping(path="/insert",consumes= {MediaType.APPLICATION_XML_VALUE,MediaType.APPLICATION_JSON_VALUE},produces= {MediaType.APPLICATION_XML_VALUE,MediaType.APPLICATION_JSON_VALUE})
	
	
	public ResponseEntity<UserRest> createUser(@Valid@RequestBody UserDetailsRequestModel userDetails)
{
	UserRest rv=new UserRest();
	rv.setFirstName(userDetails.getFirstName());
	rv.setLastName(userDetails.getLastName());
	rv.setEmail(userDetails.getEmail());
	String userid=UUID.randomUUID().toString();
	rv.setUserid(userid);
	if(users==null)
	{users=new HashMap<>();}
	users.put(userid, rv);
	return new ResponseEntity<UserRest>(rv,HttpStatus.CREATED);


}
@GetMapping(path="/user2/{userid}",produces={MediaType.APPLICATION_XML_VALUE,MediaType.APPLICATION_JSON_VALUE},consumes= {MediaType.APPLICATION_XML_VALUE,MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<UserRest> getUser2(@PathVariable String userid)
  {
	if(users.containsKey(userid)) {
		return new ResponseEntity<UserRest>(users.get(userid),HttpStatus.OK);
	}
	else {
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}}
  @PutMapping(path="/{userid}",consumes= {MediaType.APPLICATION_XML_VALUE,MediaType.APPLICATION_JSON_VALUE},produces= {MediaType.APPLICATION_XML_VALUE,MediaType.APPLICATION_JSON_VALUE})
    public UserRest updateUser(@PathVariable String userid,@Valid @RequestBody UpdateUserRequestModel userDetails)
    {
	  UserRest  stord=users.get(userid);
	  stord.setFirstName(userDetails.getFirstName());
	  stord.setLastName(userDetails.getLastName());
	  users.put(userid,stord);
	  return stord;
    }
@DeleteMapping("/{userid}")
public ResponseEntity<Void> deleteUser(@PathVariable String userid){
	users.remove(userid);
	return ResponseEntity.noContent().build();
}
}