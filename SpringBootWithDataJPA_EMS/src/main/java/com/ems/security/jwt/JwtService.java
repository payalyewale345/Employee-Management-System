package com.ems.security.jwt;
import java.security.Key;
import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    	@Value("${jwt.secret}")
	    private String secretKey;

	    @Value("${jwt.expiration}")
	    private long jwtExpiration;


    private Key getSignKey() {
        return Keys.hmacShaKeyFor(secretKey.getBytes());
    }

    //Generate JWT token
    public String generateToken(String username,String role) {

        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpiration )) 
                .signWith(getSignKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    //Extract username from token
    public String extractUsername(String token) {

        Claims claims = Jwts.parserBuilder()
                .setSigningKey(getSignKey())
                .build()
                .parseClaimsJws(token)
                .getBody();

        return claims.getSubject();
    }

    //Validate token
    public boolean validateToken(String token, UserDetails userDetails) {

        String tokenUsername = extractUsername(token);

        return tokenUsername.equals(userDetails.getUsername())
                && !isTokenExpired(token);
    }


    private boolean isTokenExpired(String token) {

        Claims claims = Jwts.parserBuilder()
                .setSigningKey(getSignKey())
                .build()
                .parseClaimsJws(token)
                .getBody();

        return claims.getExpiration().before(new Date());
    }
    
    public String extractRole(String token) {

        Claims claims = Jwts.parserBuilder()
                .setSigningKey(getSignKey())
                .build()
                .parseClaimsJws(token)
                .getBody();

        return claims.get("role", String.class);
    }

	

}
