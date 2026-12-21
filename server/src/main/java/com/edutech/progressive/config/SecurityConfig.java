package com.edutech.progressive.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;

@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http
                .csrf().disable()
                .authorizeRequests()
                // Supplier management: administrative operations are restricted to ADMIN.
                .antMatchers(HttpMethod.POST, "/supplier/**").hasAuthority("ADMIN")
                .antMatchers(HttpMethod.PUT, "/supplier/**").hasAuthority("ADMIN")
                .antMatchers(HttpMethod.DELETE, "/supplier/**").hasAuthority("ADMIN")

                // Warehouse management: only ADMIN can create, update, or delete.
                .antMatchers(HttpMethod.POST, "/warehouse/**").hasAuthority("ADMIN")
                .antMatchers(HttpMethod.PUT, "/warehouse/**").hasAuthority("ADMIN")
                .antMatchers(HttpMethod.DELETE, "/warehouse/**").hasAuthority("ADMIN")

                // Product write operations are available to ADMIN and USER.
                .antMatchers(HttpMethod.POST, "/product/**").hasAnyAuthority("ADMIN", "USER")
                .antMatchers(HttpMethod.PUT, "/product/**").hasAnyAuthority("ADMIN", "USER")
                .antMatchers(HttpMethod.DELETE, "/product/**").hasAnyAuthority("ADMIN", "USER")

                // Preserve the existing access behaviour for all other endpoints.
                .anyRequest().permitAll();
    }
}
