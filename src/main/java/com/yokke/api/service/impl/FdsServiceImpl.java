package com.yokke.api.service.impl;

import com.yokke.api.dto.FdsAggregateAccountResponse;
import com.yokke.api.dto.FdsLoginResponse;
import com.yokke.api.dto.FdsUserAccountDto;
import com.yokke.api.dto.FdsUserAccountPageResponse;
import com.yokke.api.dto.LoginRequest;
import com.yokke.api.service.FdsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class FdsServiceImpl implements FdsService {

    private final RestTemplate restTemplate;

    @Value("${fds.base-url}")
    private String baseUrl;

    @Value("${fds.auth.login-path}")
    private String loginPath;

    @Value("${fds.auth.username}")
    private String username;

    @Value("${fds.auth.password}")
    private String password;

    @Value("${fds.user-account-path}")
    private String userAccountPath;

    @Override
    public List<String> testConnection() {
        String url = baseUrl + loginPath;
        log.info("FDS testConnection → POST {}", url);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));

        HttpEntity<LoginRequest> request = new HttpEntity<>(new LoginRequest(username, password), headers);

        ResponseEntity<FdsLoginResponse> response = restTemplate.exchange(
                url, HttpMethod.POST, request, FdsLoginResponse.class);

        FdsLoginResponse body = response.getBody();
        if (body == null || !body.isSuccess()) {
            String msg = body != null ? body.getMessage() : "No response from FDS";
            throw new IllegalStateException("FDS login failed: " + msg);
        }

        List<String> setCookie = response.getHeaders().get(HttpHeaders.SET_COOKIE);
        log.info("FDS testConnection → success, set-cookie count={}",
                setCookie != null ? setCookie.size() : 0);

        return setCookie != null ? setCookie : Collections.emptyList();
    }

    @Override
    public FdsAggregateAccountResponse aggregateAccount() {
        List<String> setCookie = testConnection();
        String cookieHeader = buildCookieHeader(setCookie);

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        headers.set(HttpHeaders.COOKIE, cookieHeader);
        HttpEntity<Void> requestEntity = new HttpEntity<>(headers);

        List<FdsUserAccountDto> users = new ArrayList<>();
        int page = 0;
        int totalPages = 1;

        do {
            String url = baseUrl + userAccountPath + "?page=" + page + "&size=50";
            log.info("FDS aggregateAccount → GET {}", url);

            ResponseEntity<FdsUserAccountPageResponse> response = restTemplate.exchange(
                    url, HttpMethod.GET, requestEntity, FdsUserAccountPageResponse.class);

            FdsUserAccountPageResponse body = response.getBody();
            if (body == null || body.getContent() == null) {
                log.warn("FDS aggregateAccount: empty body on page {}", page);
                break;
            }

            users.addAll(body.getContent());
            totalPages = body.getTotalPages();
            log.info("FDS aggregateAccount: page {}/{}, {} user(s) so far", page + 1, totalPages, users.size());
            page++;

        } while (page < totalPages);

        log.info("FDS aggregateAccount: fetched {} user(s) total", users.size());
        return new FdsAggregateAccountResponse(users);
    }

    // ------------------------------------------------------------------ //
    //  Private helpers
    // ------------------------------------------------------------------ //

    /**
     * Converts Set-Cookie header values into a single Cookie header value.
     * e.g. ["JSESSIONID=abc; Path=/"] → "JSESSIONID=abc"
     */
    private String buildCookieHeader(List<String> setCookieHeaders) {
        return setCookieHeaders.stream()
                .map(c -> c.split(";")[0].trim())
                .collect(Collectors.joining("; "));
    }
}
