package com.yokke.api.service;

import com.yokke.api.dto.CreateUserRequest;
import com.yokke.api.dto.GroupAggregationItemDto;
import com.yokke.api.dto.LoginResponse;
import com.yokke.api.dto.UserAccountDto;

import java.util.List;

/**
 * Operations for the DMS UAT integration.
 *
 * <ul>
 *   <li>{@link #testConnection()} – verifies connectivity by obtaining a token.</li>
 *   <li>{@link #aggregateAccount()} – obtains a token then fetches all users.</li>
 * </ul>
 */
public interface DmsService {

    /**
     * Calls the DMS login endpoint and returns the raw response.
     * Use this to verify that the DMS UAT server is reachable and credentials are valid.
     *
     * @return the full {@link LoginResponse} from the DMS server
     */
    LoginResponse testConnection();

    /**
     * Obtains a fresh token from the DMS login endpoint, then uses it
     * to retrieve all user accounts from {@code /dms/user}.
     *
     * @return list of {@link UserAccountDto} returned by the DMS server
     */
    List<UserAccountDto> aggregateAccount();

    /**
     * Obtains a fresh token then calls {@code POST /dms/user/create} to create a new user.
     *
     * @param request the user creation payload
     * @return flattened {@link UserAccountDto} of the newly created user
     */
    UserAccountDto createUser(CreateUserRequest request);

    /**
     * Obtains a fresh token then calls {@code POST /dms/user/update} to update an existing user.
     *
     * @param request the user update payload
     * @return flattened {@link UserAccountDto} of the updated user
     */
    UserAccountDto updateUser(CreateUserRequest request);

    /**
     * Obtains a fresh token then calls {@code GET /dms/user/detail/{userId}} to fetch a single user.
     *
     * @param userId the DMS user ID
     * @return flattened {@link UserAccountDto} of the requested user
     */
    UserAccountDto getUserById(String userId);

    /**
     * Fetches roles ({@code GET /dms/role}) and group-depts ({@code GET /dms/group-dept})
     * in parallel, then merges them into a single list.
     * Role items carry {@code type = "role"}; group-dept items carry {@code type = "group"}.
     *
     * @return merged list of {@link GroupAggregationItemDto}
     */
    List<GroupAggregationItemDto> aggregateGroup();
}
