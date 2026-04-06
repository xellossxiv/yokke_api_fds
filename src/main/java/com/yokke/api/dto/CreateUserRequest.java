package com.yokke.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Request body for POST /dms/user/create on the DMS UAT server.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateUserRequest {

    @JsonProperty("id")
    private String id;

    @JsonProperty("username")
    private String username;

    @JsonProperty("userEmail")
    private String userEmail;

    @JsonProperty("groupId")
    private String groupId;

    @JsonProperty("deptId")
    private String deptId;

    @JsonProperty("roleId")
    private String roleId;

    @JsonProperty("active")
    private boolean active;
}
