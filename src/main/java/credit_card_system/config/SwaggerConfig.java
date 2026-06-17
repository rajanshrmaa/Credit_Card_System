package credit_card_system.config;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI creditCardOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Credit Card Management System API")
                        .description(
                                "Microservice-based Credit Card Management System using Spring Boot, JWT, MongoDB, MySQL and Spring AI")
                        .version("1.0")
                        .contact(new Contact()
                                .name("Rajan Sharma")
                                .email("rajan@gmail.com"))
                        .license(new License()
                                .name("Apache 2.0")));
    }
}