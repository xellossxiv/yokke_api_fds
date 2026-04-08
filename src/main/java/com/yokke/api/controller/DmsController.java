package com.yokke.api.controller;

import com.yokke.api.dto.AggregateAccountResponse;
import com.yokke.api.dto.ApiResponse;
import com.yokke.api.dto.CreateUserRequest;
import com.yokke.api.dto.GetUserByIdRequest;
import com.yokke.api.dto.GroupAggregationItemDto;
import com.yokke.api.dto.LoginResponse;
import com.yokke.api.dto.UserAccountDto;
import com.yokke.api.service.DmsService;

import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
    public ResponseEntity<AggregateAccountResponse> aggregateAccount() {
        log.info("Received request: GET /dms/aggregateaccount");

        return ResponseEntity.ok(new AggregateAccountResponse(dmsService.aggregateAccount()));
    }

    /**
     * 1. Calls {@code POST /dms/auth/login} to obtain a bearer token.
     * 2. Calls {@code POST /dms/user/create} with that token to create a new user.
     *
     * @param request the user creation payload
     * @return the newly created user account (flattened)
     */
    @PostMapping("/createuser")
    public ResponseEntity<ApiResponse<UserAccountDto>> createUser(@RequestBody CreateUserRequest request) {
        log.info("Received request: POST /dms/createuser");

        UserAccountDto result = dmsService.createUser(request);
        return ResponseEntity.ok(ApiResponse.ok(result, "User created successfully"));
    }

    /**
     * 1. Calls {@code POST /dms/auth/login} to obtain a bearer token.
     * 2. Calls {@code POST /dms/user/update} with that token to update an existing user.
     *
     * @param request the user update payload
     * @return the updated user account (flattened)
     */
    @PostMapping("/updateuser")
    public ResponseEntity<ApiResponse<UserAccountDto>> updateUser(@RequestBody CreateUserRequest request) {
        log.info("Received request: POST /dms/updateuser");

        UserAccountDto result = dmsService.updateUser(request);
        return ResponseEntity.ok(ApiResponse.ok(result, "User updated successfully"));
    }

    /**
     * 1. Calls {@code POST /dms/auth/login} to obtain a bearer token.
     * 2. Calls {@code GET /dms/user/detail/{userId}} with that token to fetch a single user.
     *
     * @param userId the DMS user ID
     * @return the user account (flattened)
     */
    @PostMapping("/user/detail")
    public ResponseEntity<ApiResponse<UserAccountDto>> getUserById(@RequestBody GetUserByIdRequest request) {
        log.info("Received request: POST /dms/user/detail, userId={}", request.getUserId());

        UserAccountDto result = dmsService.getUserById(request.getUserId());
        return ResponseEntity.ok(ApiResponse.ok(result, "User retrieved successfully"));
    }

    /**
     * 1. Calls {@code POST /dms/auth/login} to obtain a bearer token.
     * 2. Calls {@code GET /dms/role} and {@code GET /dms/group-dept} concurrently.
     * 3. Merges results: role items have {@code type = "role"},
     *    group-dept items have {@code type = "group"}.
     *
     * @return merged list of roles and group-dept entries
     */
    @GetMapping("/aggregategroup")
    public ResponseEntity<ApiResponse<List<GroupAggregationItemDto>>> aggregateGroup() {
        log.info("Received request: GET /dms/aggregategroup");

        List<GroupAggregationItemDto> result = dmsService.aggregateGroup();
        return ResponseEntity.ok(ApiResponse.ok(result, "Group aggregation successful"));
    }
}
