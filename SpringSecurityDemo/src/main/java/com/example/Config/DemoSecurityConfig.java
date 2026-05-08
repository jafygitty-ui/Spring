package com.example.Config;


import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class DemoSecurityConfig {
	
		@Bean
		UserDetailsManager userDetailsManager(DataSource dataSource) {
			return new JdbcUserDetailsManager(dataSource);
		}
	
//		@Bean
//		InMemoryUserDetailsManager userDeatailsManager() {
//			UserDetails user1 = User.builder()
//								.username("rahul")
//								.password("{noop}rah123")
//								.roles("Employee")
//								.build();
//			
//			UserDetails user2 = User.builder()
//					.username("priyanka")
//					.password("{noop}pri123")
//					.roles("Employee","Manager")
//					.build();
//			
//			UserDetails user3 = User.builder()
//					.username("preethi")
//					.password("{noop}pre123")
//					.roles("Employee","Manager","ADMIN")
//					.build();
//			
//			return new InMemoryUserDetailsManager(user1,user2,user3);
//		}
		
		@Bean
		SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
			
			http.authorizeHttpRequests(c -> 
			c
			.requestMatchers("/").hasRole("EMPLOYEE")
			.requestMatchers("/info/**").hasRole("MANAGER")
			.requestMatchers("/sys/**").hasRole("ADMIN")
			.anyRequest().authenticated())
			
			.formLogin(form -> form.loginPage("/showMyLoginPage")
									.loginProcessingUrl("/authenticateTheUser")
									.permitAll())
									.logout(logout -> logout.permitAll())
									.exceptionHandling(e -> e.accessDeniedPage("/access-denied"));
			
			return http.build();
		}

}
