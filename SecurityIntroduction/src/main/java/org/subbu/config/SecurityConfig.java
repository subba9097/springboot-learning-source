package org.subbu.config;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) {

		return http.authorizeHttpRequests(request -> request.anyRequest().authenticated())
				.formLogin(Customizer.withDefaults()).httpBasic(Customizer.withDefaults()).csrf(csrf -> csrf.disable())
				.build();

	}

//	@Bean
//	public InMemoryUserDetailsManager inMemoryUserDetailsManager() {
//
//		UserDetails user1 = User.builder().username("subbu").password(passwordEncoder().encode("Subbu@2004"))
//				.roles("USER").build();
//		UserDetails user2 = User.builder().username("chandu").password(passwordEncoder().encode("chandu@2001"))
//				.roles("USER").build();
//		UserDetails user3 = User.builder().username("akshay").password(passwordEncoder().encode("Akshay@2004"))
//				.roles("ADMIN").build();
//		UserDetails user4 = User.builder().username("pavani").password(passwordEncoder().encode("Pavani@2004"))
//				.roles("MANAGER").build();
//		UserDetails user5 = User.builder().username("gayathri").password(passwordEncoder().encode("Gayathri@2004"))
//				.roles("MANAGER").build();
//		
//		UserDetails user6 = User.withUsername("demo").password(passwordEncoder().encode("Demo@2004")).roles("USER").build();
//
//		InMemoryUserDetailsManager inMemoryUserDetailsManager = new InMemoryUserDetailsManager(user1, user2, user3,
//				user4, user5);
//
//		return inMemoryUserDetailsManager;
//
//	}

	@Bean
	public JdbcUserDetailsManager jdbcUserDetailsManager(DataSource datasource) {
//		return new JdbcUserDetailsManager(datasource);
		JdbcUserDetailsManager jdbcUserDetailsManager = new JdbcUserDetailsManager(datasource);
		jdbcUserDetailsManager
				.setUsersByUsernameQuery("SELECT customer_name,password,active FROM customers WHERE customer_name =?");
		jdbcUserDetailsManager
				.setAuthoritiesByUsernameQuery("SELECT customer_name,role FROM roles WHERE customer_name = ?");
		return jdbcUserDetailsManager;
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

}
