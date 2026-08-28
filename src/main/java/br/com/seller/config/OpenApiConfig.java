package br.com.seller.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI sellerMsOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Seller MS API")
                        .description("Microsserviço de vendedores e produtos")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Seller MS")
                                .email("contato@seller-ms.com")));
    }
}
