package com.appsdeveloperblog.photoapp.api.users;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
@EnableDiscoveryClient
/**
 * Makes the service a discoverrable service from a eureka discovery service
 * server
 */
public class PhotoAppApiUsersApplication {

	public static void main(String[] args) {
		SpringApplication.run(PhotoAppApiUsersApplication.class, args);
	}

	/**
	 * {@link org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder} has
	 * to be instantiated as it is a classic class,
	 * and annotating it as a bean allows spring to beware of it
	 * exists
	 * and can be injected anywhere needed, Singleton?
	 */
	@Bean
	public BCryptPasswordEncoder bCryptPasswordEncoder() {
		return new BCryptPasswordEncoder();
	}

}
