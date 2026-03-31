/*
 * package com.example.authantication.mysecurityservice;
 * 
 * import org.springframework.context.annotation.Bean; import
 * org.springframework.context.annotation.Configuration; import
 * org.springframework.security.authentication.AuthenticationManager; import
 * org.springframework.security.authentication.dao.DaoAuthenticationProvider;
 * import org.springframework.security.config.Customizer; import
 * org.springframework.security.config.annotation.authentication.configuration.
 * AuthenticationConfiguration; import
 * org.springframework.security.config.annotation.method.configuration.
 * EnableMethodSecurity; import
 * org.springframework.security.config.annotation.web.builders.HttpSecurity;
 * import org.springframework.security.config.annotation.web.configuration.
 * EnableWebSecurity; import
 * org.springframework.security.config.http.SessionCreationPolicy; import
 * org.springframework.security.core.userdetails.User; import
 * org.springframework.security.core.userdetails.UserDetails; import
 * org.springframework.security.core.userdetails.UserDetailsService; import
 * org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; import
 * org.springframework.security.crypto.password.PasswordEncoder; import
 * org.springframework.security.provisioning.InMemoryUserDetailsManager; import
 * org.springframework.security.web.SecurityFilterChain;
 * 
 * import com.example.authantication.service.UserService;
 * 
 * @Configuration
 * 
 * @EnableWebSecurity
 * 
 * @EnableMethodSecurity(prePostEnabled = true) public class MysecurityService {
 * 
 * @Bean SecurityFilterChain securityFiler(HttpSecurity http) throws Exception {
 * 
 * http.csrf(csrf -> csrf.disable()) .authorizeHttpRequests(aut ->
 * aut.requestMatchers("/about", "/hello", "/custom-login", "/signup")
 * .permitAll().requestMatchers("/admin").hasRole("ADMIN").anyRequest().hasRole(
 * "ADMIN")) .httpBasic(Customizer.withDefaults()) .sessionManagement(session ->
 * session.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED))
 * 
 * .logout(logout ->
 * logout.logoutUrl("/logout").logoutSuccessUrl("/about").invalidateHttpSession(
 * true) .deleteCookies("JSESSIONID").permitAll());
 * 
 * return http.build(); }
 * 
 * @Bean public PasswordEncoder passwordEncoder() { return new
 * BCryptPasswordEncoder(); }
 * 
 * 
 * @Bean UserDetailsService userDetailsService(PasswordEncoder passwordEncoder)
 * {
 * 
 * UserDetails user1 =
 * User.withUsername("yallav").password(passwordEncoder().encode("1234")).roles(
 * "USER") .build(); UserDetails user2 =
 * User.withUsername("sai").password(passwordEncoder().encode("123456")).roles(
 * "ADMIN") .build(); return new InMemoryUserDetailsManager(user1, user2); }
 * 
 * 
 * @Bean UserDetailsService userDetailsService() { return new UserService(); }
 * 
 * @Bean public DaoAuthenticationProvider
 * authenticationProvider(UserDetailsService userDetailsService, PasswordEncoder
 * passwordEncoder) {
 * 
 * DaoAuthenticationProvider provider = new
 * DaoAuthenticationProvider(userDetailsService);
 * provider.setPasswordEncoder(passwordEncoder); return provider; }
 * 
 * @Bean public AuthenticationManager
 * authenticationManager(AuthenticationConfiguration
 * authenticationConfiguration) { return
 * authenticationConfiguration.getAuthenticationManager(); }
 * 
 * }
 */