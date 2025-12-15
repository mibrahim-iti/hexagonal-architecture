package com.volvo.vehicle.infrastructure.conf;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;

@Configuration
@OpenAPIDefinition(info = @Info(title = "${swagger-ui.info.title}", version = "${swagger-ui.info.version}", description = "${swagger-ui.info.description}", contact = @Contact(name = "${swagger-ui.contact.name}", email = "${swagger-ui.contact.email}", url = "${swagger-ui.contact.url}")))
public class OpenApiConfig {
}
