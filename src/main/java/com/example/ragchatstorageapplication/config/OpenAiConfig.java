package com.example.ragchatstorageapplication.config;

import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.models.media.StringSchema;
import io.swagger.v3.oas.models.parameters.Parameter;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAiConfig {

    @Bean
    public OpenApiCustomizer globalHeaderOpenApiCustomiser(){
        return openApi -> openApi.getPaths().values().forEach(pathItem -> {
            pathItem.readOperations().forEach(operation -> {
                operation.addParametersItem(new Parameter().in(ParameterIn.HEADER.toString()).
                        name("X-API-KEY").description("api key").required(false).schema(new StringSchema()));
            });
        });
    }
}
