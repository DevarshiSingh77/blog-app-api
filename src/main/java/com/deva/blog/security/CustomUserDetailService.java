package com.deva.blog.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.deva.blog.exception.ResourceNotFoundException;
import com.deva.blog.model.User;
import com.deva.blog.repositories.UserRepo;

@Service
public class CustomUserDetailService implements UserDetailsService {
	
	
	@Autowired
	private UserRepo userRepo;
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		//loading user from database by username
		User user=this.userRepo.findByEmail(username).orElseThrow(()->new ResourceNotFoundException("User","email: "+username,0));
		
		return user;
	}

}
//Spring Security calls this with the username from the request. You find the user by email and return them. 
//		Since User implements UserDetails, it works directly.

//1. USER SENDS REQUEST
//POST /api/posts
//Header: Authorization: Basic base64("email:password")
//           ↓
//
//2. SecurityFilterChain
//→ anyRequest().authenticated() triggers check
//→ httpBasic() decodes the Base64 header
//           ↓
//
//3. AuthenticationManager
//→ receives (email, rawPassword)
//→ delegates to DaoAuthenticationProvider
//           ↓
//
//4. CustomUserDetailService
//→ loadUserByUsername(email)
//→ hits DB via userRepo.findByEmail()
//→ returns User object (implements UserDetails)
//           ↓
//
//5. BCryptPasswordEncoder
//→ matches(rawPassword, storedHashFromDB)
//→ extracts salt from stored hash
//→ re-hashes rawPassword with that salt
//→ compares → true ✅
//           ↓
//
//6. REQUEST GOES THROUGH
//→ Controller handles it