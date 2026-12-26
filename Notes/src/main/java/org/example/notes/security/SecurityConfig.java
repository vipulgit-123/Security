package org.example.notes.security;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;


@Configuration
@EnableWebSecurity
public class SecurityConfig {

    //customConfig
    @Bean
    SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) {
        http.authorizeHttpRequests((requests)
                -> requests.anyRequest().authenticated());
        http.csrf(csrf -> csrf.disable());
        http.sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS ));
        http.httpBasic(withDefaults());
        return http.build();
    }

    /*In Memor Configuration */
    @Bean
    public UserDetailsService userDetailsService() {
        InMemoryUserDetailsManager manager = new InMemoryUserDetailsManager();
//        UserDetails user1 = User.withUsername("user1").roles("USER").password("password").build();
        if(!manager.userExists("user1")) {
            manager.createUser(
                    User.withUsername("user1").password("{noop}password1").roles("USER").build()
            );
        }

        if(!manager.userExists("admin")) {
            manager.createUser(
                    User.withUsername("admin").password("{noop}password").roles("ADMIN").build()
            );
        }
        return manager;
    }

}
