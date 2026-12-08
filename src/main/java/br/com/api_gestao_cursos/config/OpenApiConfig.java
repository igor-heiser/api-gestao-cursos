package br.com.api_gestao_cursos.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 *  Responsável pela configuração da documentação da API
 */
@Configuration
public class OpenApiConfig {

    /**
     * Configura as informações gerais da API
     *
     * @return retorna a configuração da documentação da OpenAPI
     */
    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Gestão de Cursos")
                        .description("API de gerenciamento de cursos, professores, alunos e planos de ensino.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Igor Negherbon Heiser")
                        )
                );
    }

}