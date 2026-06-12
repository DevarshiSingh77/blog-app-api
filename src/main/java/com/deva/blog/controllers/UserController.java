package com.deva.blog.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deva.blog.payloads.UserDto;
import com.deva.blog.services.UserService;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/users")
public class UserController {
	
	
	
	@Autowired
	private UserService userService;
	//Post-create user
	@PostMapping("/")   //just root of that controller
	
	//Think of ResponseEntity as a courier package — the body is the item inside, the status code is the delivery label (success/failed), and headers are the package instructions.

	//@RequestBody is like a translator — the client speaks JSON, your Java code speaks Objects — @RequestBody translates between them automatically.
	public ResponseEntity<UserDto> createUser(@Valid @RequestBody UserDto userDto){
		UserDto createdUserDto=this.userService.createUser(userDto);
		return new ResponseEntity<> (createdUserDto,HttpStatus.CREATED);
	}
	
	//Put-update user
	
	@PutMapping("/{userId}")  // PUT /api/users/5
	public ResponseEntity<UserDto> updateUser(@Valid @RequestBody UserDto userDto, 
	                                          @PathVariable("userId") Integer userId) {
	    UserDto updatedUserDto = this.userService.updateUser(userDto, userId);
	    return new ResponseEntity<>(updatedUserDto, HttpStatus.OK);
	}
	//pathvarible takes userid from url 
	
	//Delete-delete user
	@DeleteMapping("/{userId}")
	public ResponseEntity<String> deleteUser(@PathVariable("userId") Integer userId){
		this.userService.deleteUser(userId);
		return new ResponseEntity<>("User Deleted successfully",HttpStatus.OK);
	}
	
	
	//Get-user fetch
	@GetMapping("/{userId}")
	public ResponseEntity<UserDto> getUserById(@PathVariable ("userId") Integer userId)
	{
		UserDto user=this.userService.getUserById(userId);
		return new ResponseEntity<>(user,HttpStatus.OK);
	}
	@GetMapping("/")
	public ResponseEntity<List<UserDto>> getAllUsers(){
		List<UserDto> userall=this.userService.getAllUsers();
		return new ResponseEntity<>(userall,HttpStatus.OK);
		
	}
	
}
