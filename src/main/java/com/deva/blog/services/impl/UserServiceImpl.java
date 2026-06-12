package com.deva.blog.services.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deva.blog.exception.ResourceNotFoundException;
import com.deva.blog.model.User;
import com.deva.blog.payloads.UserDto;
import com.deva.blog.repositories.UserRepo;
import com.deva.blog.services.UserService;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private UserRepo userRepo;
	
	@Autowired
	private ModelMapper modelMapper;

	@Override
	public UserDto createUser(UserDto userDto) {
		// TODO Auto-generated method stub
		User user=this.dtoTToUser(userDto);
		User savedUser=this.userRepo.save(user);
		
		return this.userToDto(savedUser);
	}

	@Override
	public UserDto updateUser(UserDto userDto, Integer userId) {
		// TODO Auto-generated method stub
		User user=this.userRepo.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User","Id",userId));
		//// Step 2: Update ONLY the fields client wants to change thats why not converting dtoToUser it creates new brand entity in DB
		user.setName(userDto.getName());
		user.setEmail(userDto.getEmail());
		user.setPassword(userDto.getPassword());
		user.setAbout(userDto.getAbout());
		User updatedUser=this.userRepo.save(user);
		UserDto userDto1=this.userToDto(updatedUser);
		
		
		return userDto1;
	}

	@Override
	public UserDto getUserById(Integer userId) {
		// TODO Auto-generated method stub
		User user=this.userRepo.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User","Id",userId));
		
		return this.userToDto(user);
	}

	@Override
	public List<UserDto> getAllUsers() {
		// TODO Auto-generated method stub
		List<User> users=this.userRepo.findAll();
		List<UserDto> userdto=users.stream().map(user->this.userToDto(user)).collect(Collectors.toList());
		
		return userdto;
	}

	@Override
	public void deleteUser(Integer userId) {
		// TODO Auto-generated method stub
		User user=this.userRepo.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User","Id",userId));
		this.userRepo.delete(user);

	}
	
	private User dtoTToUser(UserDto userDto) {
		User user=this.modelMapper.map(userDto,User.class);
//		user.setId(userDto.getId());
//		user.setName(userDto.getName());
//		user.setEmail(userDto.getEmail());
//		user.setAbout(userDto.getAbout());
//		user.setPassword(userDto.getPassword());
		return user;
	}
	
	private UserDto userToDto(User user) {
	    UserDto userDto = this.modelMapper.map(user,UserDto.class);
//	    userDto.setId(user.getId());
//	    userDto.setName(user.getName());
//	    userDto.setEmail(user.getEmail());
//	    userDto.setAbout(user.getAbout());
//	    userDto.setPassword(user.getPassword());
	    return userDto;
	}

}
//- This is UserServiceImpl — the ACTUAL implementation of UserService interface
//- implements UserService means it must define all 5 methods declared in the interface

//@Autowired
//- Injects UserRepo automatically by Spring — no need to create object manually

//createUser() — only method fully implemented right now
//- Step 1: converts incoming UserDto → User entity (dtoToUser)
//- Step 2: saves User entity to DB via userRepo.save()
//- Step 3: converts saved User entity → UserDto (userToDto)
//- Step 4: returns the UserDto back to caller (Controller)

//updateUser(), getUserById(), getAllUsers(), deleteUser()
//- Not implemented yet — returning null or void (TODO stubs, will be filled later)

//dtoToUser() — private helper method
//- Converts UserDto (API layer) → User Entity (DB layer)
//- Manually maps each field: id, name, email, about, password
//- Called BEFORE saving to DB

//userToDto() — private helper method
//- Converts User Entity (DB layer) → UserDto (API layer)
//- Manually maps each field back
//- Called AFTER fetching from DB, before returning to client

//Flow inside createUser():
//Client sends UserDto
//  → dtoToUser()   converts to Entity
//  → userRepo.save() saves to DB
//  → userToDto()   converts back to Dto
//  → returns UserDto to client


//*****************************************************************//


//"this" keyword refers to the current instance of the class (UserServiceImpl here)

//this.userRepo.save(user)
//- "this.userRepo" refers to the userRepo field of THIS class
//- WHY: makes it clear we are using the class field, not a local variable

//this.dtoToUser(userDto)
//- calls dtoToUser() method of THIS class
//- WHY: makes it explicit that the method belongs to current class, improves readability

//this.userToDto(savedUser)
//- calls userToDto() method of THIS class
//- WHY: same as above, explicitly saying "use MY method, not any external one"

//When to use "this" vs not using it
//- this.userRepo  → same as just writing userRepo (no difference here)
//- BUT if a local variable and class field have same name, "this" removes confusion
//Example:
//private String name;         // class field
//public void setName(String name) {
//    this.name = name;        // this.name = class field, name = method parameter
//}

//Summary
//- this = "belonging to this object/class"
//- WHY we use it: clarity, avoids naming conflicts, makes code more readable
