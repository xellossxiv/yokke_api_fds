package com.yokke.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Flattened user account returned by the /dms/aggregateaccount endpoint.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class UserAccountDto {

    @JsonProperty("id")
    private String id;

    @JsonProperty("username")
    private String username;

    @JsonProperty("name")
    private String name;

    @JsonProperty("userEmail")
    private String userEmail;

    /** Flattened from status.name */
    @JsonProperty("status")
    private String status;

    /** Flattened from role.name */
    @JsonProperty("role")
    private String role;

    /** Flattened from group.id */
    @JsonProperty("groupId")
    private String groupId;

    /** Flattened from group.name */
    @JsonProperty("groupName")
    private String groupName;

    /** Flattened from dept.id */
    @JsonProperty("departmentId")
    private String departmentId;

    /** Flattened from dept.name */
    @JsonProperty("departmentName")
    private String departmentName;
}
