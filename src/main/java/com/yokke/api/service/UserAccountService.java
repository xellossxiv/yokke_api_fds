package com.yokke.api.service;

import com.yokke.api.dto.UserAccountDto;

import java.util.List;

/**
 * Contract for user-account operations against the DMS API.
 */
public interface UserAccountService {

    /**
     * Fetches all user accounts from the remote DMS API.
     *
     * @return list of {@link UserAccountDto}
     */
    List<UserAccountDto> getAllUsers();

    /**
     * Fetches a single user account by its ID from the remote DMS API.
     *
     * @param userId the unique user account ID
     * @return the matching {@link UserAccountDto}
     */
    UserAccountDto getUserById(String userId);
}
