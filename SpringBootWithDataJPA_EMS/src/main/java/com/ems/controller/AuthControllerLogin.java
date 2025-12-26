package com.ems.controller;

import org.springframework.beans.factory.annotation.Autowired;

//package com.ems.controller;

//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import com.ems.security.jwt.*;
import com.ems.service.CustomUserDetailService;
import com.ems.DTO.*;

@RestController
@RequestMapping("/api/auth")
public class AuthControllerLogin {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;
    
    @Autowired
    private CustomUserDetailService userdetailservice;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {

        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                request.getUsername(),
                request.getPassword()
            )
        );
        
        //this is used to get user details after authentication
        UserDetails userdetails = userdetailservice.loadUserByUsername(request.getUsername());
        
        
        //extract role from authorities
        String role = userdetails.getAuthorities().
        		iterator().
        		next().getAuthority().
        		replace("ROLE_","");
        
       
        //generate token with role
        String token = jwtService.generateToken(userdetails.getUsername(),role);
        
       
        
       AuthResponse authresponse = new AuthResponse(
    		   token,
    		   request.getUsername(),
    		   role,
    		   "login successfully"); 
       
       
        return ResponseEntity.ok(authresponse);
    }
}
