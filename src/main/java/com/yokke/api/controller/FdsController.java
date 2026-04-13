package com.yokke.api.controller;

import com.yokke.api.dto.ApiResponse;
import com.yokke.api.dto.FdsAggregateAccountResponse;
import com.yokke.api.service.FdsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/fds")
@RequiredArgsConstructor
public class FdsController {

    private final FdsService fdsService;

    /**
     * Verifies FDS credentials and returns the Set-Cookie headers from the FDS login response.
     */
    @GetMapping("/test_connection")
    public ResponseEntity<ApiResponse<List<String>>> testConnection() {
        log.info("Received request: GET /fds/test_connection");

        List<String> setCookie = fdsService.testConnection();
        return ResponseEntity.ok(ApiResponse.ok(setCookie, "FDS connection successful"));
    }

    /**
     * Logs in to FDS, then retrieves all user accounts across all pages.
     */
    @GetMapping("/aggregateaccount")
    public ResponseEntity<FdsAggregateAccountResponse> aggregateAccount() {
        log.info("Received request: GET /fds/aggregateaccount");
        return ResponseEntity.ok(fdsService.aggregateAccount());
    }
}
