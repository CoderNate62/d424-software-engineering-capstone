package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig extends WebSecurityConfigurerAdapter {

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http
                .authorizeRequests()
                .antMatchers("/favicon.ico","/register", "/process_register", "/h2-console/**").permitAll() // allow anonymous access to /register, /process_register and /h2-console/**
                .anyRequest().authenticated() // all other requests require authentication
                .and()
                .formLogin()
                .loginPage("/login") // custom login page
                .defaultSuccessUrl("/mainscreen", true)
                .permitAll()
                .and()
                .logout()
                .logoutSuccessUrl("/login") // redirect to login page after logout
                .permitAll();

        http.csrf().disable(); // disable CSRF protection
        http.headers().frameOptions().disable(); // disable frame options
    }

    @Override
    public void configure(WebSecurity web) throws Exception {
        web.ignoring().antMatchers("/css/**", "/js/**", "/images/**");
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
