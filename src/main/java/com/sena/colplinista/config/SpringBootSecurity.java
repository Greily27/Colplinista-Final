package com.sena.colplinista.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SpringBootSecurity {

	@Bean
	BCryptPasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http, CustomSuccessHandler successHandler) throws Exception {
		http.authorizeHttpRequests(auth -> auth
				// Rutas públicas (no requieren autenticación)
				.requestMatchers("/", "/nosotros", "/contacto", "/artes", "/blog", "/matriculas", "/usuario/sesion",
						"/usuario/save", "/assets/**", "/css/**", "/js/**", "/images/", "/fonts/", "/vendor/")
				.permitAll()

				// Rutas protegidas por rol
				.requestMatchers("/admin/**").hasRole("ADMIN").requestMatchers("/docente/").hasRole("DOCENTE")
				.requestMatchers("/director/").hasRole("DIRECTOR_CURSO").requestMatchers("/estudiante/")
				.hasRole("ESTUDIANTE")

				// Todo lo demás requiere autenticación
				.anyRequest().authenticated())
				.formLogin(form -> form.loginPage("/usuario/sesion").loginProcessingUrl("/login")
						.usernameParameter("documento").passwordParameter("password").successHandler(successHandler)
						.permitAll())
				.logout(logout -> logout.logoutUrl("/logout").logoutSuccessUrl("/usuario/sesion?logout").permitAll())
				.csrf(csrf -> csrf.disable());

		return http.build();
	}
}