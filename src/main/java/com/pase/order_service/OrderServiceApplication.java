package com.pase.order_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

/**
 * Punto de entrada del microservicio de órdenes ({@code order-service}).
 *
 * <p>{@code @ConfigurationPropertiesScan} registrará los records de configuración (p. ej. las propiedades JWT).
 */
@SpringBootApplication
@ConfigurationPropertiesScan
public class OrderServiceApplication {

	/**
	 * Arranca la aplicación Spring Boot.
	 *
	 * @param args argumentos de línea de comandos
	 */
	public static void main(String[] args) {
		SpringApplication.run(OrderServiceApplication.class, args);
	}

}
