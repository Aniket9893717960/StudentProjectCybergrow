package com.example.config;

import com.example.repository.StudentRepository;
import com.example.service.CustomStudentDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }

//    @Bean
//    public CustomStudentDetailsService userDetailsService(StudentRepository studentRepo) {
//        return new CustomStudentDetailsService(studentRepo);
//    }



//    @Bean
//    public InMemoryUserDetailsManager userDetailsService() {
//        UserDetails student = User.withUsername("name")
//                .password("{noop}password") // {noop} = no encoding
//                .roles("STUDENT")
//                .build();
//
//        return new InMemoryUserDetailsManager(student);
//    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
//                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/students/*").permitAll()
                        .anyRequest().authenticated()
                )
                //.formLogin(Customizer.withDefaults())
                .formLogin(form -> form
//                        .loginPage("/login")       // (if you have custom login page)
                        .defaultSuccessUrl("/students/sort", true) // ✅ always redirect here
                        .permitAll()
                )
                .httpBasic(Customizer.withDefaults());
//                .formLogin(form -> form.disable()) // disable login form
//                .httpBasic(httpBasic -> httpBasic.disable()); // disable basic auth
        return http.build();
    }
}
