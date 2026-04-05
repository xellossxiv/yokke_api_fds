package com.yokke.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Top-level response envelope returned by the DMS login endpoint.
 *
 * <pre>
 * {
 *   "message": "",
 *   "success": true,
 *   "result": {
 *     "user": {},
 *     "token": "...",
 *     "sessionid": "",
 *     "changepassword": false
 *   }
 * }
 * </pre>
 */
@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class LoginResponse {

    private String message;
    private boolean success;
    private Result result;

    @Data
    @NoArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Result {
        private String token;
        private String sessionid;
        private boolean changepassword;
    }
}
