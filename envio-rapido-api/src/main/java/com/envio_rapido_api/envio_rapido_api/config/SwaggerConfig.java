package com.envio_rapido_api.envio_rapido_api.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.aspectj.apache.bcel.classfile.Module;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI envioRapidoOpenAPI() {
        return new OpenAPI()
                .addSecurityItem(new SecurityRequirement().addList("bearerAuth"))
                .components(new io.swagger.v3.oas.models.Components()
                        .addSecuritySchemes("bearerAuth",
                                new SecurityScheme()
                                        .name("bearerAuth")
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                                        .description("Insira o token JWT gerado no login, no formato: Bearer {token}")))
                .info(new Info()
                        .title("Envio Rápido API")
                        .description("""
                                API REST desenvolvida em Java + Spring Boot 3 para cálculo e gerenciamento de envios.
                                Inclui integração com o serviço Melhor Envio para consulta de valores e prazos de frete.
                                """)
                        .version("v1.0.0")
                        .contact(new Contact()
                                .name("Marcelo Bianco")
                                .email("marcelo.bianco@gft.com")
                                .url("https://git.gft.com/meih/envio-rapido-api"))
                        .license(new License()
                                .name("Apache License 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")))
                .externalDocs(new ExternalDocumentation()
                        .description("Repositório do Projeto no GitLab")
                        .url("https://git.gft.com/meih/envio-rapido-api"));
    }
}