package com.ems.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

import com.ems.security.jwt.JwtService;
import com.ems.service.CustomUserDetailService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Configuration
public class jwtAuthenticationFilter extends OncePerRequestFilter
{
	@Autowired
	private JwtService jwtService;
	
	@Autowired
	private CustomUserDetailService userDetailService;
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException
	{
		
		String authHeader = request.getHeader("Authorization"); //used to read authorization header...because jwt is sent in http header..without this header user is unauthentiacted
		
		String token = null;//it filled only when jwt is present
		String username = null;
		
		
		if (authHeader != null && authHeader.startsWith("Bearer "))
		{
			token = authHeader.substring(7);//bearer is 7 character...so we remove it to get a pure token
			username = jwtService.extractUsername(token);//extract username from token payload
		}
		
		if(username != null && SecurityContextHolder.getContext().getAuthentication()==null)
		{
			UserDetails userDetails = userDetailService.loadUserByUsername(username);
			
			if(jwtService.validateToken(token, userDetails))
			{
				
				
				UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
						userDetails,
						null,
						userDetails.getAuthorities());
				
				authToken.setDetails(
						new WebAuthenticationDetailsSource().buildDetails(request));
				
				System.out.println("Authorities = " + userDetails.getAuthorities());

				
				SecurityContextHolder.getContext().setAuthentication(authToken);
			}
		}
		
		filterChain.doFilter(request, response);
		
		
		
	}

}
