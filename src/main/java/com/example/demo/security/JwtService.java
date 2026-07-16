package com.example.demo.security;

import java.util.Date;

import org.springframework.stereotype.Service;
import java.security.Key;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {
	private static final String SECRET_KEY = "mysecretkeymysecretkeymysecretkey123456";
	private final Key key=Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
	
	public String generationToken(String username) {
		return Jwts.builder()
				.subject(username)
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis()+ 1000*60*60))
				.signWith(key)
				.compact();
	}
	public String extractUsername(String toke) {
		Claims claims =Jwts.parser()
				.verifyWith((javax.crypto.SecretKey) key)
				.build()
				.parseSignedClaims(toke).getPayload();
		return claims.getSubject();
	}
	
	public boolean isTokenValid(String token,String usename) {
		return extractUsername(token).equals(usename);
	}

}
