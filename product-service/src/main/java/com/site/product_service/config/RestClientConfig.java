package com.site.product_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.net.http.HttpClient;
import java.time.Duration;

@Configuration
public class RestClientConfig {

    @Bean("categoryRestClient")
    public RestClient categoryRestClient() {
        return createRestClient("http://localhost:8081");
    }

    @Bean("supplierRestClient")
    public RestClient supplierRestClient() {
        return createRestClient("http://localhost:8082");
    }

    private RestClient createRestClient(String baseUrl) {
        HttpClient httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(3))
                .build();

        JdkClientHttpRequestFactory factory =
                new JdkClientHttpRequestFactory(httpClient);

        factory.setReadTimeout(Duration.ofSeconds(5));

        return RestClient.builder()
                .baseUrl(baseUrl)
                .requestFactory(factory)
                .requestInterceptor((request, body, execution) -> {

                    ServletRequestAttributes attributes =
                            (ServletRequestAttributes)
                                    RequestContextHolder.getRequestAttributes();

                    if (attributes != null) {
                        String authorization =
                                attributes.getRequest()
                                        .getHeader("Authorization");

                        if (authorization != null) {
                            request.getHeaders().set(
                                    "Authorization", authorization);
                        }
                    }

                    return execution.execute(request, body);
                })
                .build();
    }
}

