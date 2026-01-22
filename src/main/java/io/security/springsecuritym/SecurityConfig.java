package io.security.springsecuritym;

import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

public class SecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		http
			.authorizeHttpRequests(
				auth -> auth.anyRequest().authenticated()
			)
			.formLogin(form -> form
				.loginPage("/loginPage")
				.loginProcessingUrl("/loginProc")
				.defaultSuccessUrl("/", true)
				.failureUrl("/login")
				.usernameParameter("userId")
				.passwordParameter("passwd")
				.successHandler(
					(request, response, authentication) -> {
						System.out.println("authentication: " + authentication.getName());
						response.sendRedirect("/hone");
					}
				).failureHandler((request, response, exception) -> {
					System.out.println("exception: " + exception.getMessage());
					response.sendRedirect("/login");
				})
				.permitAll()
			);

		return http.build();
	}
}
