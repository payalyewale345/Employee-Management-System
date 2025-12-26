package com.ems.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import com.ems.security.jwt.JwtAuthenticationEntryPoint;
import com.ems.security.jwt.jwtAccessDeniedHandler;

@Configuration
@EnableMethodSecurity
public class SecurityConfig
{
	@Autowired
	private jwtAuthenticationFilter jwtFilter;
	
	@Autowired
	private jwtAccessDeniedHandler accessDeniedHandler;
	
	@Autowired
	private JwtAuthenticationEntryPoint authenticationEntryPoint;
	
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http)throws Exception
	{
		http.csrf(csrf->csrf.disable())
		.exceptionHandling(ex -> ex.authenticationEntryPoint(authenticationEntryPoint)
				.accessDeniedHandler(accessDeniedHandler)) 
		
		.authorizeHttpRequests(auth->auth
				
				//public
				.requestMatchers("/api/auth/**").permitAll()
				
				//Employee+Admin 
				.requestMatchers(HttpMethod.GET,"/api/employees/**")
				.hasAnyRole("ADMIN","EMPLOYEE")
				
				//ADMIN ONLY
				.requestMatchers(HttpMethod.POST,"/api/employees/**")
				.hasRole("ADMIN")
				
				.requestMatchers(HttpMethod.PUT,"/api/employees/**")
				.hasRole("ADMIN")
				
				.requestMatchers(HttpMethod.DELETE,"/api/employees/**")
				.hasRole("ADMIN")
				
				//IF anything else then this is authentificate
				.anyRequest().authenticated()).
		sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
		
		 http.addFilterBefore(jwtFilter,
	                UsernamePasswordAuthenticationFilter.class);
		
				
		return http.build();
		
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
	    return new BCryptPasswordEncoder();
	}
	
	 @Bean
	    public AuthenticationManager authenticationManager(
	            AuthenticationConfiguration config) throws Exception {
	        return config.getAuthenticationManager();
	    }
	 
	 
}
