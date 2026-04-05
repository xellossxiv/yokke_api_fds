package com.yokke.api.service.impl;

import com.yokke.api.dto.UserAccountDto;
import com.yokke.api.service.UserAccountService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Implementation that delegates all HTTP calls to the DMS remote API.
 *
 * <p>The base URL and optional auth token are injected from
 * {@code application.yml}.  The service adds the required headers
 * (Accept, Content-Type, Authorization) to every outgoing request.</p>
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserAccountServiceImpl implements UserAccountService {

    private final RestTemplate restTemplate;

    /** Base URL of the DMS server, e.g. https://192.168.1.10 */
    @Value("${dms.api.base-url}")
    private String baseUrl;

    /** Path to the user-account resource */
    @Value("${dms.api.user-account-path:/dms/user/user-account}")
    private String userAccountPath;

    /**
     * Bearer token for DMS authentication.
     * Leave empty in application.yml if the endpoint is public.
     */
    @Value("${dms.api.auth-token:}")
    private String authToken;

    // ------------------------------------------------------------------ //

    @Override
    public List<UserAccountDto> getAllUsers() {
        String url = baseUrl + userAccountPath;
        log.info("Calling DMS API → GET {}", url);

        ResponseEntity<UserAccountDto[]> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                buildRequestEntity(),
                UserAccountDto[].class
        );

        UserAccountDto[] body = response.getBody();
        if (body == null) {
            log.warn("DMS returned an empty body for getAllUsers");
            return Collections.emptyList();
        }

        log.info("DMS returned {} user account(s)", body.length);
        return Arrays.asList(body);
    }

    @Override
    public UserAccountDto getUserById(String userId) {
        String url = baseUrl + userAccountPath + "/" + userId;
        log.info("Calling DMS API → GET {}", url);

        ResponseEntity<UserAccountDto> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                buildRequestEntity(),
                UserAccountDto.class
        );

        UserAccountDto user = response.getBody();
        log.info("DMS returned user: {}", user != null ? user.getUsername() : "null");
        return user;
    }

    // ------------------------------------------------------------------ //
    //  Private helpers
    // ------------------------------------------------------------------ //

    /**
     * Builds an {@link HttpEntity} with standard headers.
     * Adds Bearer token header only when {@code dms.api.auth-token} is set.
     */
    private HttpEntity<Void> buildRequestEntity() {
        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        headers.setContentType(MediaType.APPLICATION_JSON);

        if (authToken != null && !authToken.isBlank()) {
            headers.setBearerAuth(authToken);
            log.debug("Added Authorization header to DMS request");
        }

        return new HttpEntity<>(headers);
    }
}
