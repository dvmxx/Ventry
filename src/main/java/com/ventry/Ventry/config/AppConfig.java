package com.ventry.Ventry.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

//contains bean definitions, tells Spring to create object and manage it
//@Autowired RestTemplate knows where to get it
@Configuration
public class AppConfig {

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
