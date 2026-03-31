//package com.example.authantication.controller;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//import org.springframework.web.context.request.RequestContextHolder;
//import org.springframework.web.context.request.ServletRequestAttributes;
//
//import com.example.authantication.entity.User;
//import com.example.authantication.service.UserService;
//
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpSession;
//
//@RequestMapping
//@RestController
//public class UserController {
//
//	private final PasswordEncoder passwordEncoder;
//
//	private final UserDetailsService userDetailsService;
//
//	@Autowired
//	private AuthenticationManager authenticationManager;
//
//	@Autowired
//	UserService userService;
//
//	public UserController(PasswordEncoder passwordEncoder, UserDetailsService userDetailsService) {
//		super();
//		this.passwordEncoder = passwordEncoder;
//		this.userDetailsService = userDetailsService;
//	}
//
//	@PostMapping("/signup")
//	public String signupUser(@RequestBody User user) {
//		boolean result = userService.createUser(user);
//		if (result)
//			return "Profile is created";
//		else
//			return "if user is already exists please check or profile is not created";
//	}
//
//	@GetMapping("/about")
//	@PreAuthorize("hasAnyRole('ADMIN','USER')")
//	public String about() {
//		return "This is public about page - no login needed!";
//	}
//
//	@GetMapping("/hello")
//	@PreAuthorize("isAuthenticated()")
//	public String hello() {
//		return "Hi all";
//	}
//
//	@PostMapping("/custom-login")
//	public ResponseEntity<String> login(@RequestBody User user) {
//		UserDetails userDetails = userService.loadUserByUsername(user.getUsername());
//
//		if (passwordEncoder.matches(user.getPassword(), userDetails.getPassword())) {
//			UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(user.getUsername(),
//					user.getPassword());
//			Authentication auth = authenticationManager.authenticate(token);
//			SecurityContextHolder.getContext().setAuthentication(auth);
//
//			HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes())
//					.getRequest();
//			HttpSession session = request.getSession(true);
//			session.setAttribute(HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY,
//					SecurityContextHolder.getContext());
//
//			System.out.println("Authenticated user: " + auth.getName());
//			System.out.println("Roles: " + auth.getAuthorities());
//
//			return ResponseEntity.ok("Login Success - Session created for " + auth.getName());
//		}
//		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User not found → go to signup ");
//	}
//
//	@GetMapping("/admin")
//	@PreAuthorize("hasRole('USER')")
//	public String admin() {
//		return "admin can access only this";
//	}
//
//	@GetMapping("/any")
//	@PreAuthorize("hasRole('ADMIN')")
//	public String trail() {
//		return "admin can accessble";
//	}
//
//	@GetMapping("/logout")
//	public ResponseEntity<String> logout(HttpServletRequest request) {
//		
//		/*
//		 * HttpSession session = request.getSession(false);
//		 * 
//		 * if (session != null) session.invalidate();
//		 * 
//		 * SecurityContextHolder.clearContext();
//		 */
//		return ResponseEntity.ok("Logout Successfully. Session cleared");
//
//	}
//}
