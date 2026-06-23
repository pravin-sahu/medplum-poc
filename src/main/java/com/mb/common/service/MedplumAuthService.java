package com.mb.common.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.reactive.function.client.WebClient;
import java.time.Instant;
import java.util.Map;



@Service
@Slf4j

@RequiredArgsConstructor
public class MedplumAuthService {

    @Value("${medplum.base-url}")
    private String baseUrl;

    @Value("${medplum.client-id}")
    private String clientId;

    @Value("${medplum.client-secret}")
    private String clientSecret;

    private final WebClient webClient;
    private String cachedToken;
    private Instant tokenExpiry;


    public String getAccessToken() {
        // Return cached token if still valid
        if (cachedToken != null && Instant.now().isBefore(tokenExpiry)) {
            return cachedToken;
        }
        return fetchNewToken();
    }

    private String fetchNewToken() {
        Map<String, String> body = Map.of(
            "grant_type", "client_credentials",
            "client_id", clientId,
            "client_secret", clientSecret
        );

        Map response = webClient.post()
                .uri("/oauth2/token")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .bodyValue(buildFormData(body))
                .retrieve()
                .bodyToMono(Map.class)
                .block();

        cachedToken = (String) response.get("access_token");
        int expiresIn = (int) response.get("expires_in");
        tokenExpiry = Instant.now().plusSeconds(expiresIn - 60);

        return cachedToken;
    }

    private MultiValueMap<String, String> buildFormData(Map<String, String> data) {
        MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        data.forEach(form::add);
        return form;
    }
}