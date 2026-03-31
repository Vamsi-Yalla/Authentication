package com.example.authantication.jwt;

import java.util.Date;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JWTUtils {

	private final String secretKey = "mySuperSecretKeyForJWTAuthentication2026VamsiHyderabadIndia";

	public String generateToken(String userName,String role) {

		return Jwts.builder().subject(userName)
				.claim("role", role)
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 2))
				.signWith(Keys.hmacShaKeyFor(secretKey.getBytes())).compact();
	}
	
	public String generateRefreshToken(String userName, String role) {
		
	return	Jwts.builder().subject(userName)
			.claim("role", role)
		.issuedAt(new Date())
		.expiration(new Date(System.currentTimeMillis()+1000*60*60*24*7))
		.signWith(Keys.hmacShaKeyFor(secretKey.getBytes())).compact();
	}

	public boolean isTokenValid(String token, UserDetails userdeatils) {
		String name = extractUserNameFromToken(token);
		return name.equals(userdeatils.getUsername()) && !isTokenExpired(token) ;
	}

	public String extractUserNameFromToken(String token) {
		return Jwts.parser().verifyWith(Keys.hmacShaKeyFor(secretKey.getBytes())).build().parseSignedClaims(token)
				.getPayload().getSubject();
	}

	public boolean isTokenExpired(String token) {
		Date exDate = Jwts.parser().verifyWith(Keys.hmacShaKeyFor(secretKey.getBytes())).build()
				.parseSignedClaims(token).getPayload().getExpiration();

		return exDate.before(new Date());

	}
	
	public String extractRole(String token) {
		return Jwts.parser()
				.verifyWith(Keys.hmacShaKeyFor(secretKey.getBytes()))
				.build()
				.parseSignedClaims(token)
				.getPayload()
				.get("role", String.class);
	}

}
