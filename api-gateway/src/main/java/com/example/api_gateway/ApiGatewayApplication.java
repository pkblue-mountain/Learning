package com.example.api_gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ApiGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiGatewayApplication.class, args);
	}

	// @Bean
	// public RouteLocator gatewayRouter(RouteLocatorBuilder builder) {
	// 	return builder.routes()
	// 			.route("employee-service", r -> r.path("/employees/**")
	// 					.uri("lb://EMPLOYEE-SERVICE"))
	// 			.route("department-service", r -> r.path("/departments/**")
	// 					.uri("lb://DEPARTMENT-SERVICE"))
	// 			.build();
	// }

}
