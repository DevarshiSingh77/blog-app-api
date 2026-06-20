package com.deva.blog.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.deva.blog.security.CustomUserDetailService;
import com.deva.blog.security.JwtAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private CustomUserDetailService customUserDetailService;

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter; // NEW

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/auth/login", "/auth/register").permitAll() // NEW: allow login/register without a token
                .anyRequest().authenticated()
            )
            // NEW: no HTTP sessions — every request must carry its own JWT
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            // REMOVED: .httpBasic(Customizer.withDefaults())  ← replaced by JWT filter below
            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class); // NEW

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    } // ← orchestrator, decides who handles it

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(customUserDetailService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }
    // Calls CustomUserDetailService to load the user by username
    // Uses BCryptPasswordEncoder to verify the raw password against the stored hash

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
/*
 *	csrf().disable() — CSRF protection is for browser-based apps (prevents fake form submissions). Since this is a REST API consumed by mobile/frontend clients, you disable it.
	anyRequest().authenticated() — Every single endpoint needs a logged-in user. No anonymous access.
	httpBasic() — Accept credentials as a Base64-encoded username:password in the request header. Simple for testing.


 *
 *
 *
 *
 * SPRING SECURITY CONFIG NOTES
 * =============================
 * 
 * WHY NOT WebSecurityConfigurerAdapter?
 * - Deprecated in Spring Security 5.7, removed in 6.x
 * - Old way: extend WebSecurityConfigurerAdapter + override configure()
 * - New way: plain @Configuration class + declare SecurityFilterChain @Bean
 *
 * WHY LAMBDA STYLE? (.csrf(csrf -> csrf.disable()) instead of .csrf().disable())
 * - Chained style is deprecated in Spring Security 5.7+
 * - Lambda style is the modern correct approach, no squiggly lines
 *
 * WHAT EACH LINE DOES:
 * - .csrf(csrf -> csrf.disable())
 *      Disables CSRF protection (not needed in REST APIs, we use JWT instead)
 *
 * - .authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
 *      Every endpoint requires the user to be logged in
 *      Later: use .requestMatchers("/public/**").permitAll() for open routes
 *
 * - .httpBasic(Customizer.withDefaults())
 *      Enables HTTP Basic Auth (username:password in Base64 in request header)
 *      Test in Postman: Authorization tab -> Basic Auth -> enter credentials
 *
 * - return http.build()
 *      Builds the final SecurityFilterChain bean Spring uses to filter requests
 *
 * HOW CHAINING WORKS (Builder Pattern):
 * - Each method on HttpSecurity returns 'this' (the same object)
 * - So http.csrf(...).authorizeHttpRequests(...).httpBasic(...)
 *   is same as calling each method separately on http
 *
 * REQUEST FLOW:
 * Incoming request -> CSRF check (disabled) -> is authenticated? -> yes: allow / no: 401
 */