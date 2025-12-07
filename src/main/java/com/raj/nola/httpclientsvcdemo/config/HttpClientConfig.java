package com.raj.nola.httpclientsvcdemo.config;

import com.raj.nola.httpclientsvcdemo.client.BreweryClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class HttpClientConfig {


    @Bean
    public RestClient restClient() {
        return RestClient.builder()
                .baseUrl("https://api.openbrewerydb.org")
                .defaultHeader("User-Agent", "SpringBootHttpClient/1.0")
                .build();
    }

    @Bean
    public BreweryClient httpClientService(RestClient restClient) {
        HttpServiceProxyFactory factory = HttpServiceProxyFactory
                .builderFor(RestClientAdapter.create(restClient))
                .build();

        return factory.createClient(BreweryClient.class);
    }

}
