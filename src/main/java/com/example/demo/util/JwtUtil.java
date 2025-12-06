package com.example.demo.util;

import java.util.Date;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.SignatureException;

public class JwtUtil {
	
	
	private static final String SECRET_KEY = "85058242438505824243rahulsecreatKeyrahulsecreatKey";

    public static String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // 1 hour
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)
                .compact();
    }
    private static JwtParser getJwtParser() {
        return Jwts.parser()
                .setSigningKey(SECRET_KEY)
                .build();
    }

    
    public static Claims parseToken(String token) {
        try {
        	return getJwtParser()
                    .parseClaimsJws(token)
                    .getBody();
        } catch (SignatureException e) {
            throw new RuntimeException("Invalid JWT signature.");
        }
    }

    public static void main(String[] args) {
        String token = generateToken("user1234");
        System.out.println("Generated Token: " + token);
        Claims claims = parseToken(token);
        System.out.println("Claims: " + claims.getSubject());
    }

}
