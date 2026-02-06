package com.school.attendance_service.client;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class StudentClient {
    private final WebClient webClient;

    public StudentClient(WebClient webClient) {
        this.webClient = webClient;
    }

    public boolean isStudentExists(int registrationNumber) {
        try {
            webClient.get()
                    .uri("http://localhost:8080/students/{id}", registrationNumber)
                    .retrieve()
                    .bodyToMono(Object.class)
                    .block();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
