package com.deva.blog.services;
import  com.deva.blog.payloads.UserDto;
import java.util.List;
public interface UserService {
	
	UserDto createUser(UserDto user);
	UserDto updateUser(UserDto user,Integer userId);
	UserDto getUserById(Integer userId);
	List<UserDto> getAllUsers();
	void deleteUser(Integer userId);

}
//- This is a Service Interface — defines WHAT operations are available, not HOW
//- Any class that implements this must provide logic for all 5 methods
//- createUser()   → takes UserDto, saves new user, returns saved UserDto
//- updateUser()   → takes UserDto + userId, updates that user, returns updated UserDto
//- getUserById()  → takes userId, returns that single user as UserDto
//- getAllUsers()  → returns List of all users as UserDto
//- deleteUser()   → takes userId, deletes that user, returns nothing (void)
//- Uses UserDto (not Entity) — keeps DB layer hidden from outside
//- Actual logic is written in a separate class e.g. UserServiceImpl that implements this
//- Flow: Controller -> UserService (interface) -> UserServiceImpl (real logic) -> Repository -> DB