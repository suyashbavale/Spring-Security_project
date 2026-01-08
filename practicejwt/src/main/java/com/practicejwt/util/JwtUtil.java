package com.practicejwt.util;

import java.security.Key;
import java.util.Date;
import org.springframework.stereotype.Component;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	
public final String SECRET_KEY = "secretkeysecretkeysecretkeysecretkey126655666";
	
	private Key key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
	
	//For generate a token and store data in it
	public String genereteToken(String name) {
		return Jwts.
				builder()
				.setSubject(name)
				.signWith(key).setIssuedAt(new Date()).setExpiration(new Date(System.currentTimeMillis()+60*1000*60))
				.compact();
	}
	
	//for get the data present inside token
	public String getUserName(String token) {
		return Jwts
				.parserBuilder()
				.setSigningKey(key)
				.build()
				.parseClaimsJws(token)
				.getBody().getSubject();
	}
	
	//for check if give token is expired or not 
	public boolean isValid(String token) {
		 Date date = Jwts
				.parserBuilder()
				.setSigningKey(key)
				.build()
				.parseClaimsJws(token)
				.getBody().getExpiration();
		 return date.after(new Date())?true:false;
	}
	
	//for check if the given not token is expired and give data is same
	public boolean validate(String token, String name) {
		String username = getUserName(token);
		return username.equalsIgnoreCase(name) && isValid(token);
	}
}
