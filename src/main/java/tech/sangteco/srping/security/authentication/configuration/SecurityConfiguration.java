package tech.sangteco.srping.security.authentication.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.SecurityFilterChain;
import tech.sangteco.srping.security.authentication.model.DemoUser;
import tech.sangteco.srping.security.authentication.service.DemoUserDetailsService;

import java.util.List;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http.authorizeHttpRequests(auth -> {
            auth.requestMatchers("/").permitAll();
            auth.requestMatchers("/css/*").permitAll();
            auth.requestMatchers("/favicon.ico").permitAll();
            auth.requestMatchers("/favicon.svg").permitAll();
            auth.requestMatchers("/error").permitAll();
            auth.anyRequest().authenticated();
        }).formLogin(formLogin -> formLogin.defaultSuccessUrl("/private")).build();
    }

    @Bean
    UserDetailsService userDetailsService() {
        return new DemoUserDetailsService(new DemoUser("sang", "password", "josh@example.com", List.of("user", "admin")),
                new DemoUser("daniel", "password", "daniel@example.com", List.of("user")));
    }
}
