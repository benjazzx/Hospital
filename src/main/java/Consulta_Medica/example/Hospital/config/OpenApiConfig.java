package Consulta_Medica.example.Hospital.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI hospitalOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Consulta Médica")
                        .description("Backend para la gestión de pacientes, médicos y consultas médicas")
                        .version("v1"));
    }
}
