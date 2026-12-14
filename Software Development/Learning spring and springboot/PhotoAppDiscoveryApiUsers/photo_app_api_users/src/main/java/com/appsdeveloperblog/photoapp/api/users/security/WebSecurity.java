package com.appsdeveloperblog.photoapp.api.users.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.expression.WebExpressionAuthorizationManager;
import org.springframework.util.AntPathMatcher;

import com.netflix.discovery.converters.Auto;

@Configuration
@EnableWebSecurity
public class WebSecurity {

    private Environment environment;

    @Autowired
    public WebSecurity(Environment environment) {
        this.environment = environment;
    }

    @Bean
    protected SecurityFilterChain configure(HttpSecurity httpSecurity) throws Exception {
        // To temporarily disable the request forgery
        httpSecurity.csrf().disable();

        // To authorize unsecure request at this endpoint (Temporarily)
        httpSecurity.authorizeRequests(requests -> {
            try {
                requests
                        // just to test without enforcing security
                        // .requestMatchers(HttpMethod.POST, "/users").permitAll()
                        .requestMatchers(HttpMethod.POST, "/users")
                        .access(
                                // new WebExpressionAuthorizationManager("hasIpAddress('"+
                                environment.getProperty("gateway.ip").toString()
                // + "')")
                )
                        .requestMatchers("/h2-console/**").permitAll()
                        .and()
                        .sessionManagement(management -> management
                                .sessionCreationPolicy(SessionCreationPolicy.STATELESS));
            } catch (Exception e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        });

        httpSecurity.headers().frameOptions().disable();

        return httpSecurity.build();
    }

}
