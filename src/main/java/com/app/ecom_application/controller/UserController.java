package com.app.ecom_application.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.app.ecom_application.dto.UserRequest;
import com.app.ecom_application.dto.UserResponse;
import com.app.ecom_application.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
// @RequiredArgsConstructor (lombok annotation)it will generate the constructor with required argument.
//required arguments are final fields and fields with constraints such as @NonNull
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {
	
	//we can use Autowired annotation or constructor or we can use of 
	//lombok annotation RequiredArgsConstructor by making private final UserService userService 
	//@Autowired   
	private final UserService userService;
	
	//instance of userservice provided in constructor 
	
//	public UserController(UserService userService) {
//		this.userService = userService;
//	}

	//@RequestMapping(value = "/api/users", method = RequestMethod.GET)
	//instead of GetMapping annotation we can use RequestMapping(request mapping at method level)(works same)
	@GetMapping
	public ResponseEntity<List<UserResponse>> getAllUsers()
	{
	
		return new ResponseEntity<>(userService.fetchAllUsers(), HttpStatus.OK) ;
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<UserResponse> getUser(@PathVariable Long id)
	{
		/*
		User user=userService.fetchUser(id);
		if(user==null)
		{
			return ResponseEntity.notFound().build();
		}
		
		return ResponseEntity.ok(user);
		*/
		
		return userService.fetchUser(id)
				.map(ResponseEntity::ok)
				.orElseGet(()-> ResponseEntity.notFound().build());
	}


	@PostMapping
	public ResponseEntity<String> createUser(@RequestBody UserRequest userRequest)
	{
		userService.addUser(userRequest);
		return  new ResponseEntity<>("User Added Successfully",HttpStatus.OK) ;
	}

	@PutMapping("/{id}")
	public ResponseEntity<String> updateUser(@PathVariable Long id,@RequestBody UserRequest updatedUserRequest)
	{
		boolean updated=userService.updateUser(id, updatedUserRequest);
		if(updated)
		{
			return ResponseEntity.ok("user added successfully");
		}
		return  ResponseEntity.notFound().build() ;
	}

	
	
}













































