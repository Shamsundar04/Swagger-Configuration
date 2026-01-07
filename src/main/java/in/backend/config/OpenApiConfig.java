package in.backend.config;

import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    // Group 1: User APIs
    @Bean
    public GroupedOpenApi userApi() {
        return GroupedOpenApi.builder()
                .group("User-Module")
                .packagesToScan("in.backend.rest.user")
                .build();
    }

    // Group 2: Flight APIs
    @Bean
    public GroupedOpenApi flightApi() {
        return GroupedOpenApi.builder()
                .group("Flight-Module")
                .packagesToScan("in.backend.rest.flight")
                .build();
    }
    
    // Group 3: Base APIs
    @Bean
    public GroupedOpenApi baseApi() {
    	return GroupedOpenApi.builder()
    		   .group("Base Module")
    		   .packagesToScan("in.backend.rest")
    		   .build();
    }
}
