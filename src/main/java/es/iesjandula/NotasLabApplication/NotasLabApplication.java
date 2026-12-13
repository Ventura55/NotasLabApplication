package es.iesjandula.NotasLabApplication;

import es.iesjandula.NotasLabApplication.model.Note;
import es.iesjandula.NotasLabApplication.repository.NoteRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@SpringBootApplication
public class NotasLabApplication {

	public static void main(String[] args) {
		SpringApplication.run(NotasLabApplication.class, args);
	}

	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		return http
				.csrf(csrf -> csrf.disable())
				.authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
				.httpBasic(Customizer.withDefaults())
				.build();
	}

	@Bean
	UserDetailsService users() {
		UserDetails userA = User.withDefaultPasswordEncoder()
				.username("usuarioA")
				.password("ClaveFicticia1!")
				.roles("USER")
				.build();
		UserDetails userB = User.withDefaultPasswordEncoder()
				.username("usuarioB")
				.password("ClaveFicticia2!")
				.roles("USER")
				.build();
		return new InMemoryUserDetailsManager(userA, userB);
	}

	@Bean
	CommandLineRunner initData(NoteRepository repo) {
		return args -> {
			repo.save(new Note("Nota 1 de A", "Dato de prueba de usuarioA", "usuarioA"));
			repo.save(new Note("Nota 2 de B", "Dato de prueba de usuarioB", "usuarioB"));
		};
	}
}
