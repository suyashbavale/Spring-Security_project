package com.practicejwt.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApplicationException {

	@ExceptionHandler(io.jsonwebtoken.ExpiredJwtException.class)
	public String ExpiredJwtException(io.jsonwebtoken.ExpiredJwtException e) {
		return "Token Expired";
	}
}
