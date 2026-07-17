package com.soft.security;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;

import java.security.Key;
import java.util.Date;
@Service
public class JwtService {

	 @Value("${jwt.secret}")
	    private String secret;

	    @Value("${jwt.expiration}")
	    private long expiration;

	    private Key getSignInKey() {
	        return Keys.hmacShaKeyFor(secret.getBytes());
	    }

	    public String generateToken(String username) {
	        return Jwts.builder()
	                .subject(username)
	                .issuedAt(new Date())
	                .expiration(new Date(System.currentTimeMillis() + expiration))
	                .signWith(getSignInKey(), SignatureAlgorithm.HS256)
	                .compact();
	    }

	    public String extractUsername(String token) {

	        Claims claims = Jwts.parser()
	                .verifyWith((javax.crypto.SecretKey) getSignInKey())
	                .build()
	                .parseSignedClaims(token)
	                .getPayload();

	        return claims.getSubject();
	    }

	    public boolean isTokenValid(String token, String username) {

	        return extractUsername(token).equals(username)
	                && !isTokenExpired(token);
	    }

	    private boolean isTokenExpired(String token) {

	        Claims claims = Jwts.parser()
	                .verifyWith((javax.crypto.SecretKey) getSignInKey())
	                .build()
	                .parseSignedClaims(token)
	                .getPayload();

	        return claims.getExpiration().before(new Date());
	    }
	

}
