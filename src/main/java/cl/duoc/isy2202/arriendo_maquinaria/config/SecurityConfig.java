package cl.duoc.isy2202.arriendo_maquinaria.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

  @Bean
  public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http
      .csrf(csrf -> csrf.disable())
      .authorizeHttpRequests(auth -> auth
        .requestMatchers("/", "/login", "/css/**", "/img/**", "/equipos").permitAll()
        .requestMatchers("/recetas").permitAll()
        .requestMatchers("/equipos/*").authenticated()
        .anyRequest().authenticated()
      )
      .formLogin(form -> form.loginPage("/login").defaultSuccessUrl("/equipos", true).permitAll())
      .logout(logout -> logout.logoutUrl("/logout").logoutSuccessUrl("/").permitAll());
    return http.build();
  }

  @Bean
  public UserDetailsService users(PasswordEncoder encoder) {
    var admin = User.withUsername("admin").password(encoder.encode("Admin.123")).roles("ADMIN").build();
    var maria = User.withUsername("maria").password(encoder.encode("Maria.123")).roles("USER").build();
    var juan  = User.withUsername("juan").password(encoder.encode("Juan.123")).roles("USER").build();
    return new InMemoryUserDetailsManager(admin, maria, juan);
  }

  @Bean
  public PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); }
}