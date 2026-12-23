package com.edutech.progressive.config;

import com.edutech.progressive.jwt.JwtRequestFilter;
import com.edutech.progressive.service.impl.UserLoginServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.http.HttpMethod;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    @Autowired
    private UserLoginServiceImpl userDetailsService;

    @Autowired
    private JwtRequestFilter jwtRequestFilter;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    protected void configure(
            AuthenticationManagerBuilder auth) throws Exception {

        auth.userDetailsService(userDetailsService)
                .passwordEncoder(passwordEncoder);
    }

    @Override
    protected void configure(HttpSecurity http) throws Exception {

        http
            .cors()
            .and()
            .csrf().disable()

            .authorizeRequests()

            .antMatchers("/user/register", "/user/login")
                .permitAll()

            .antMatchers(HttpMethod.OPTIONS, "/**")
                .permitAll()

            .antMatchers(HttpMethod.GET, "/doctor/**")
                .hasAnyRole("PATIENT", "DOCTOR")

            .antMatchers(HttpMethod.POST, "/doctor/**")
                .hasRole("DOCTOR")

            .antMatchers(HttpMethod.PUT, "/doctor/**")
                .hasRole("DOCTOR")

            .antMatchers(HttpMethod.DELETE, "/doctor/**")
                .hasRole("DOCTOR")

            .antMatchers(HttpMethod.GET, "/patient/**")
                .hasRole("DOCTOR")

            .antMatchers(HttpMethod.POST, "/patient/**")
                .hasRole("DOCTOR")

            .antMatchers(HttpMethod.PUT, "/patient/**")
                .hasAnyRole("PATIENT", "DOCTOR")

            .antMatchers(HttpMethod.DELETE, "/patient/**")
                .hasRole("DOCTOR")

            .antMatchers(HttpMethod.GET, "/clinic/**")
                .hasAnyRole("PATIENT", "DOCTOR")

            .antMatchers("/clinic/**")
                .hasRole("DOCTOR")

            .antMatchers(HttpMethod.GET, "/appointment/**")
                .hasAnyRole("PATIENT", "DOCTOR")

            .antMatchers("/appointment/**")
                .hasAnyRole("PATIENT", "DOCTOR")

            .anyRequest()
                .authenticated()

            .and()
            .sessionManagement()
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS);

        http.addFilterBefore(
                jwtRequestFilter,
                UsernamePasswordAuthenticationFilter.class);
    }

    @Bean
    @Override
    public AuthenticationManager authenticationManagerBean()
            throws Exception {

        return super.authenticationManagerBean();
    }
}