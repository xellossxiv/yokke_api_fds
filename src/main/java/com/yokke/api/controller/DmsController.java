package com.yokke.api.controller;

import com.yokke.api.dto.ApiResponse;
import com.yokke.api.dto.LoginResponse;
import com.yokke.api.dto.UserAccountDto;
import com.yokke.api.service.DmsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Endpoints that exercise the DMS UAT integration.
 *
 * <pre>
 * GET /dms/test_connection   – verifies credentials by calling the login endpoint
 * GET /dms/aggregateaccount  – fetches a token then retrieves all DMS users
 * </pre>
 */
@Slf4j
@RestController
@RequestMapping("/dms")
@RequiredArgsConstructor
public class DmsController {

    private final DmsService dmsService;

    /**
     * 1. Calls {@code POST /dms/auth/login} with configured credentials.
     *
     * @return the raw login response from the DMS UAT server
     */
    @GetMapping("/test_connection")
    public ResponseEntity<ApiResponse<LoginResponse>> testConnection() {
        log.info("Received request: GET /dms/test_connection");

        LoginResponse result = dmsService.testConnection();

        if (result == null || !result.isSuccess()) {
            String msg = result != null ? result.getMessage() : "No response from DMS";
            return ResponseEntity.status(502).body(ApiResponse.error(502, "DMS connection failed: " + msg));
        }

        return ResponseEntity.ok(ApiResponse.ok(result, "DMS connection successful"));
    }

    /**
     * 1. Calls {@code POST /dms/auth/login} to obtain a bearer token.
     * 2. Calls {@code GET /dms/user} with that token to retrieve all users.
     *
     * @return list of all user accounts from the DMS UAT server
     */
    @GetMapping("/aggregateaccount")
    public ResponseEntity<ApiResponse<List<UserAccountDto>>> aggregateAccount() {
        log.info("Received request: GET /dms/aggregateaccount");

        List<UserAccountDto> users = dmsService.aggregateAccount();

        return ResponseEntity.ok(
                ApiResponse.ok(users, "Aggregated " + users.size() + " user account(s) from DMS")
        );
    }
}
