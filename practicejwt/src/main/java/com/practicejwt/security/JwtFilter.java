package com.practicejwt.security;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import com.practicejwt.util.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter{
	
	@Autowired
	private JwtUtil jwtUtil;
	
	@Autowired
	SecurityAuthenticationService securityAuthenticationService;
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)throws ServletException, IOException {
	
		//client application has to read the data using token name
		String jwtToken = request.getHeader("Authorization");
		String emailId = null;
		
		if(jwtToken!=null && !jwtToken.isBlank() && !jwtToken.isEmpty()) {
			System.out.println("Once per request : Token is present: Valid token "+jwtToken);
			emailId = jwtUtil.getUserName(jwtToken);
			System.out.println("Once per request data present in the token "+emailId);
		}
		else {
			System.out.println("One per request invalid token : Token is not present add the token "+jwtToken);
		}	
		
		if(emailId!=null && SecurityContextHolder.getContext().getAuthentication()==null) {
			System.out.println("Once per request filter: loading data from database "+emailId);
			UserDetails userDetails = securityAuthenticationService.loadUserByUsername(emailId);
			
			boolean isValidToken = jwtUtil.validate(jwtToken, userDetails.getUsername());
			System.out.println("Once per request filter : valid token : "+isValidToken);
			
			if(isValidToken) {
				UsernamePasswordAuthenticationToken athenticationToken = new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
				athenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				SecurityContextHolder.getContext().setAuthentication(athenticationToken);
			}
			else {
				System.out.println("Invalid  token check jwd token");
			}
			
		}
		filterChain.doFilter(request, response);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
