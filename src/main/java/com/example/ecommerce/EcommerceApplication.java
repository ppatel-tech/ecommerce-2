package com.example.ecommerce;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @SpringBootApplication is a convenience annotation that combines three
 *                        things:
 *                        1. @Configuration: Marks this class as a source of
 *                        bean definitions.
 *                        2. @EnableAutoConfiguration: Tells Spring Boot to
 *                        start adding beans based
 *                        on classpath settings, other beans, and various
 *                        property settings.
 *                        3. @ComponentScan: Tells Spring to look for other
 *                        components, configurations,
 *                        and services in the 'com.example.ecommerce' package,
 *                        allowing it to find
 *                        our Controllers, Services, and Repositories.
 */
@SpringBootApplication
public class EcommerceApplication {

	/**
	 * The main method is the entry point of the Java application.
	 * It uses SpringApplication.run() to launch the application.
	 */
	public static void main(String[] args) {
		/**
		 * This line starts the entire Spring framework, initializes the
		 * database connection, scans for components, and starts the
		 * embedded Tomcat web server.
		 */
		SpringApplication.run(EcommerceApplication.class, args);
	}

}
