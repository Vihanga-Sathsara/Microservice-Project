package lk.ijse.authapi.service;

import lk.ijse.authapi.dto.LoginRequestDto;
import lk.ijse.authapi.dto.LoginResponseDto;
import lk.ijse.authapi.model.AuthModel;
import lk.ijse.authapi.repository.AuthRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;

@Service
public class AuthService {
    private final WebClient webClient;
    private final AuthRepository authRepository;

    @Value("${external.iot.base-url:NOT_SET}")
    private String iotBaseUrl;

    public AuthService(WebClient.Builder webClientBuilder, AuthRepository authRepository) {
        this.webClient = webClientBuilder.build();
        this.authRepository = authRepository;
    }


    public LoginResponseDto login(LoginRequestDto request) {

        LoginResponseDto response = webClient.post()
                .uri(iotBaseUrl + "/auth/login")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(LoginResponseDto.class)
                .block();

        if (response != null) {
            AuthModel existing = authRepository.findByUsername(request.getUsername()).block();

            if (existing != null) {
                existing.setAccessToken(response.getAccessToken());
                existing.setRefreshToken(response.getRefreshToken());
                authRepository.save(existing).block();
            } else {
                AuthModel authToken = new AuthModel(
                        request.getUsername(),
                        response.getAccessToken(),
                        response.getRefreshToken()
                );
                authRepository.save(authToken).block();
            }
        }

        return response;
    }

    public LoginResponseDto refreshByUsername(String username) {
        AuthModel saved = authRepository.findByUsername(username).block();

        if (saved == null) {
            throw new RuntimeException("No saved token found for username: " + username);
        }

        LoginResponseDto refreshRequest = new LoginResponseDto(saved.getRefreshToken());

        LoginResponseDto refreshed = webClient.post()
                .uri(iotBaseUrl + "/auth/refresh")
                .bodyValue(refreshRequest)
                .retrieve()
                .bodyToMono(LoginResponseDto.class)
                .block();

        if (refreshed != null) {
            saved.setAccessToken(refreshed.getAccessToken());

            if (refreshed.getRefreshToken() != null && !refreshed.getRefreshToken().isBlank()) {
                saved.setRefreshToken(refreshed.getRefreshToken());
            }

            authRepository.save(saved).block();
        }

        return refreshed;
    }

    public String register(LoginRequestDto request) {
        return webClient.post()
                .uri(iotBaseUrl + "/auth/register")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }

    public AuthModel getTokenByUsername(String username) {
        return authRepository.findByUsername(username).block();
    }

    public String getValidAccessToken(String username) {
        AuthModel saved = authRepository.findByUsername(username).block();

        if (saved == null) {
            throw new RuntimeException("No token found for username: " + username);
        }

        String currentAccessToken = saved.getAccessToken();

        try {
            webClient.get()
                    .uri(iotBaseUrl + "/devices")
                    .header("Authorization", "Bearer " + currentAccessToken)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            return currentAccessToken;

        } catch (WebClientResponseException e) {
            if (e.getStatusCode().value() == 401) {
                System.out.println("Access token expired. Refreshing automatically...");

                LoginResponseDto refreshed = refreshByUsername(username);

                if (refreshed != null) {
                    return refreshed.getAccessToken();
                }

                throw new RuntimeException("Failed to refresh access token");
            }

            throw e;
        }
    }
}
