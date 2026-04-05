package com.yokke.api.service;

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
}
