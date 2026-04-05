package com.yokke.api.service.impl;

import com.yokke.api.dto.DmsUserListApiResponse;
import com.yokke.api.dto.LoginRequest;
import com.yokke.api.dto.LoginResponse;
import com.yokke.api.dto.UserAccountDto;
import com.yokke.api.service.DmsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.List;

/**
 * Implements DMS UAT operations:
 * <ol>
 *   <li>POST {@code /dms/auth/login} to obtain a bearer token.</li>
 *   <li>GET  {@code /dms/user} using that token to fetch all users.</li>
 * </ol>
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DmsServiceImpl implements DmsService {

    private final RestTemplate restTemplate;

    @Value("${dms-uat.base-url}")
    private String baseUrl;

    @Value("${dms-uat.auth.login-path}")
    private String loginPath;

    @Value("${dms-uat.auth.username}")
    private String username;

    @Value("${dms-uat.auth.password}")
    private String password;

    @Value("${dms-uat.user-path}")
    private String userPath;

    // ------------------------------------------------------------------ //

    @Override
    public LoginResponse testConnection() {
        String url = baseUrl + loginPath;
        log.info("testConnection → POST {}", url);

        HttpEntity<LoginRequest> request = buildLoginRequest();
        ResponseEntity<LoginResponse> response = restTemplate.exchange(
                url, HttpMethod.POST, request, LoginResponse.class);

        LoginResponse body = response.getBody();
        log.info("testConnection result → success={}", body != null && body.isSuccess());
        return body;
    }

    @Override
    public List<UserAccountDto> aggregateAccount() {
        // Step 1 – get token
        String token = fetchToken();

        // Step 2 – use token to get all users
        String url = baseUrl + userPath;
        log.info("aggregateAccount → GET {}", url);

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        headers.setBearerAuth(token);

        ResponseEntity<DmsUserListApiResponse> response = restTemplate.exchange(
                url, HttpMethod.GET, new HttpEntity<>(headers), DmsUserListApiResponse.class);

        DmsUserListApiResponse body = response.getBody();
        if (body == null || body.getResult() == null || body.getResult().getData() == null) {
            log.warn("aggregateAccount: DMS returned an empty body");
            return Collections.emptyList();
        }

        List<UserAccountDto> users = body.getResult().getData().stream()
                .map(raw -> raw.toUserAccountDto())
                .toList();

        log.info("aggregateAccount: received {} user(s)", users.size());
        return users;
    }

    // ------------------------------------------------------------------ //
    //  Private helpers
    // ------------------------------------------------------------------ //

    /**
     * Calls the login endpoint and extracts the bearer token from the response.
     *
     * @return the token string
     * @throws IllegalStateException if the login fails or the token is absent
     */
    private String fetchToken() {
        LoginResponse loginResponse = testConnection();

        if (loginResponse == null || !loginResponse.isSuccess()) {
            throw new IllegalStateException("DMS login failed: " +
                    (loginResponse != null ? loginResponse.getMessage() : "null response"));
        }

        LoginResponse.Result result = loginResponse.getResult();
        if (result == null || result.getToken() == null || result.getToken().isBlank()) {
            throw new IllegalStateException("DMS login succeeded but token was absent in response");
        }

        log.debug("fetchToken: token obtained successfully");
        return result.getToken();
    }

    /**
     * Builds an {@link HttpEntity} for the login POST request.
     */
    private HttpEntity<LoginRequest> buildLoginRequest() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        return new HttpEntity<>(new LoginRequest(username, password), headers);
    }
}
