package com.mock.exam.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configures OpenAPI / Swagger UI metadata for the application.
 */
@Configuration
public class OpenApiConfig {

	@Bean
	public OpenAPI examOpenApi() {
		return new OpenAPI()
			.info(new Info()
				.title("Exam Application API")
				.version("v1")
				.description("REST API for user signup, signin, and session-based authentication"));
	}
}
