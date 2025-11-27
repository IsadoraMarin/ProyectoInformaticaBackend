package com.pasteleriamilsabores.config;

import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@Configuration
@OpenAPIDefinition(info = @Info(title = "Pasteleria Mil Sabores API", version = "v1", description = "Documentación OpenAPI"))
public class OpenApiConfig {

}