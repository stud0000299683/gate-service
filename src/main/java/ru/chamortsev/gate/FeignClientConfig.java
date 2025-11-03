package ru.chamortsev.gate;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.chamortsev.gate.client.ApiClient;
import ru.chamortsev.gate.client.api.StudentDataApi;

@Configuration
public class FeignClientConfig {

    @Bean
    public StudentDataApi studentDataApi() {
        ApiClient apiClient = new ApiClient();
        apiClient.setBasePath("http://localhost:8083"); // URL data-service
        return apiClient.buildClient(StudentDataApi.class);
    }
}