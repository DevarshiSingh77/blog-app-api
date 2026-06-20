package com.deva.blog.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deva.blog.payloads.JwtAuthRequest;
import com.deva.blog.payloads.JwtAuthResponse;
import com.deva.blog.security.CustomUserDetailService;
import com.deva.blog.security.JwtTokenHelper;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private JwtTokenHelper jwtTokenHelper;

	@Autowired
	private CustomUserDetailService customUserDetailService;

	@PostMapping("/login")
	public ResponseEntity<JwtAuthResponse> login(@RequestBody JwtAuthRequest request) {

		authenticate(request.getUsername(), request.getPassword());

		UserDetails userDetails = customUserDetailService.loadUserByUsername(request.getUsername());

		String token = jwtTokenHelper.generateToken(userDetails);

		JwtAuthResponse response = new JwtAuthResponse(token, userDetails.getUsername());

		return ResponseEntity.ok(response);
	}

	private void authenticate(String username, String password) {
		UsernamePasswordAuthenticationToken authToken =
				new UsernamePasswordAuthenticationToken(username, password);
		try {
			authenticationManager.authenticate(authToken);
		} catch (BadCredentialsException e) {
			throw new BadCredentialsException("Invalid username or password");
		}
	}
}