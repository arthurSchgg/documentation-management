package br.com.gestao_documentacao.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenApi() {

        Server localServer = new Server()
                .url("http://localhost:8282")
                .description("Gestão de Documentação");

        return new OpenAPI()
                .info(new Info()
                        .title("gestao-documentacao")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Arthur Miguel Schlichting")
                                .email("arthurms2904@gmail.com")
                                .url("v1/api/produtos")));
    }
}
