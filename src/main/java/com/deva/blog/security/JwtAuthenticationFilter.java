package com.deva.blog.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	@Autowired
	private JwtTokenHelper jwtTokenHelper;

	@Autowired
	private UserDetailsService userDetailsService;

	@Override
	protected void doFilterInternal(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response,
			@NonNull FilterChain filterChain) throws ServletException, IOException {

		String requestHeader = request.getHeader("Authorization");
		// requestHeader looks like: "Bearer eyJhbGciOiJIUzI1NiJ9....."

		String username = null;
		String token = null;

		if (requestHeader != null && requestHeader.startsWith("Bearer ")) {
			token = requestHeader.substring(7); // strip "Bearer "
			try {
				username = jwtTokenHelper.getUsernameFromToken(token);
			} catch (IllegalArgumentException e) {
				System.out.println("Unable to get JWT Token");
			} catch (io.jsonwebtoken.ExpiredJwtException e) {
				System.out.println("JWT Token has expired");
			} catch (io.jsonwebtoken.MalformedJwtException e) {
				System.out.println("Invalid JWT Token");
			}
		} else {
			logger.debug("JWT Token does not begin with Bearer String");
		}

		// Only authenticate if username found AND not already authenticated in this request
		if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {

			UserDetails userDetails = userDetailsService.loadUserByUsername(username);

			if (Boolean.TRUE.equals(jwtTokenHelper.validateToken(token, userDetails))) {

				UsernamePasswordAuthenticationToken authenticationToken =
						new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

				authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

				// This is the key step — tells Spring Security "this request is authenticated"
				SecurityContextHolder.getContext().setAuthentication(authenticationToken);
			}
		}

		filterChain.doFilter(request, response);
	}

}
//Request comes in
//↓
//Read "Authorization" header
//↓
//Does it start with "Bearer "?  → No → skip, pass to next filter
//↓ Yes
//Extract token, get username from it
//↓
//Is user already authenticated in this request? → Yes → skip
//↓ No
//Load UserDetails from DB (via UserDetailsService)
//↓
//Is token valid for this user? → No → skip
//↓ Yes
//Set Authentication in SecurityContext  ← this is what makes the request "logged in"
//↓
//Continue filter chain