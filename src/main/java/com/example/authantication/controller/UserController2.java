package com.example.authantication.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException.Unauthorized;

import com.example.authantication.entity.User;
import com.example.authantication.jwt.JWTUtils;
import com.example.authantication.service.UserService;

import jakarta.servlet.http.HttpServletRequest;

@RequestMapping
@RestController
public class UserController2 {

	private final PasswordEncoder passwordEncoder;

	private final UserDetailsService userDetailsService;

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	UserService userService;

	@Autowired
	JWTUtils jwtUtils;

	public UserController2(PasswordEncoder passwordEncoder, UserDetailsService userDetailsService) {
		super();
		this.passwordEncoder = passwordEncoder;
		this.userDetailsService = userDetailsService;
	}

	@PostMapping("/signup")
	public String signupUser(@RequestBody User user) {
		boolean result = userService.createUser(user);
		if (result)
			return "Profile is created";
		else
			return "if user is already exists please check or profile is not created";
	}

	@GetMapping("/about")
	public String about() {
		return "This is public about page - no login needed!";
	}

	@GetMapping("/hello")
	public String hello() {
		return "Hi all";
	}

	@PostMapping("/custom-login")
	public ResponseEntity<Map<String, String>> login(@RequestBody User user) {

		Authentication auth = authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));

		if (auth.isAuthenticated()) {
			String jwtToken = jwtUtils.generateToken(user.getUsername());
			String refreshToken = jwtUtils.generateRefreshToken(user.getUsername());
			Map<String, String> tokens = new HashMap<>();
			tokens.put("accessToken",jwtToken);
			tokens.put("refreshToken",refreshToken);
			return ResponseEntity.ok(tokens);
		}

		System.out.println("Authenticated user: " + auth.getName());
		System.out.println("Roles: " + auth.getAuthorities());

		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
	}

	@GetMapping("/admin")
	public String admin() {
		return "admin can access only this";
	}

	@GetMapping("/any")
	public String trail() {
		return "admin can accessble";
	}

	@GetMapping("/logout")
	public ResponseEntity<String> logout(HttpServletRequest request) {

		/*
		 * HttpSession session = request.getSession(false);
		 * 
		 * if (session != null) session.invalidate();
		 * 
		 * SecurityContextHolder.clearContext();
		 */
		return ResponseEntity.ok("Logout Successfully. Session cleared");

	}

	public ResponseEntity<Map<String, String>> refreshToken(@RequestBody Map<String, String> request) {
		String refresh = request.get("refresh");
		String userName = jwtUtils.extractUserNameFromToken(refresh);
		if (null != userName) {
			String refreshToken = jwtUtils.generateRefreshToken(userName);
			Map<String, String> result = new HashMap<String, String>();
			result.put("new Refresh Token", refreshToken);
			return ResponseEntity.ok(result);
		}

		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
	}
}
