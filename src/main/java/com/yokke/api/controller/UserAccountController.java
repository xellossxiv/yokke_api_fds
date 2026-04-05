package com.yokke.api.controller;

import com.yokke.api.dto.ApiResponse;
import com.yokke.api.dto.UserAccountDto;
import com.yokke.api.service.UserAccountService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller exposing user-account endpoints.
 *
 * <p>All endpoints wrap their result in the standardised
 * {@link ApiResponse} envelope before returning to the caller.</p>
 *
 * <pre>
 * GET  /api/v1/users          → list all employee accounts
 * GET  /api/v1/users/{userId} → get a single employee by ID
 * </pre>
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserAccountController {

    private final UserAccountService userAccountService;

    /**
     * Retrieve all user accounts from the DMS system.
     *
     * @return 200 OK with a list of {@link UserAccountDto} objects
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<UserAccountDto>>> getAllUsers() {
        log.info("Received request: GET /api/v1/users");

        List<UserAccountDto> users = userAccountService.getAllUsers();

        return ResponseEntity.ok(
                ApiResponse.ok(users, "Successfully retrieved " + users.size() + " user account(s)")
        );
    }

    /**
     * Retrieve a single user account by its unique ID.
     *
     * @param userId the DMS user account ID (path variable)
     * @return 200 OK with the matching {@link UserAccountDto}
     */
    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserAccountDto>> getUserById(
            @PathVariable("userId") String userId) {

        log.info("Received request: GET /api/v1/users/{}", userId);

        UserAccountDto user = userAccountService.getUserById(userId);

        if (user == null) {
            return ResponseEntity.status(404).body(
                    ApiResponse.error(404, "User not found with id: " + userId)
            );
        }

        return ResponseEntity.ok(
                ApiResponse.ok(user, "User account retrieved successfully")
        );
    }
}
