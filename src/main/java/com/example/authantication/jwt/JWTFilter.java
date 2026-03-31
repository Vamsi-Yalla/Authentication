package com.example.authantication.jwt;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@Component
public class JWTFilter extends OncePerRequestFilter {

	private final UserDetailsService userDetailsService;
	private final JWTUtils jwtUtils;

	public JWTFilter(UserDetailsService userDetailsService, JWTUtils jwtUtils) {
		this.userDetailsService = userDetailsService;
		this.jwtUtils = jwtUtils;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		String authHeader = request.getHeader("Authorization");

		if (authHeader != null && authHeader.startsWith("Bearer ")) {
			String token = authHeader.substring(7);

			try {
				String username = jwtUtils.extractUserNameFromToken(token);
				String role = jwtUtils.extractRole(token);

				if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {

					//UserDetails userDetails = userDetailsService.loadUserByUsername(username);
				
					//if (jwtUtils.isTokenValid(token, userDetails)) {
					//	UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
						//		userDetails, null, userDetails.getAuthorities());
						
						List<SimpleGrantedAuthority> authorities =
					            List.of(new SimpleGrantedAuthority(role));

					    UsernamePasswordAuthenticationToken authToken =
					            new UsernamePasswordAuthenticationToken(username, null, authorities);

						SecurityContextHolder.getContext().setAuthentication(authToken);

						System.out.println("JWT Token validated successfully for user: " + username);
						//System.out.println("Roles granted: " + userDetails.getAuthorities());
					}
				}
			} catch (Exception e) {
				System.out.println("JWT Token validation failed: " + e.getMessage());
			}
		}

		filterChain.doFilter(request, response);
	}
}