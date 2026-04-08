package com.yokke.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Raw response from POST /dms/user/create on the DMS UAT server.
 */
@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class DmsCreateUserApiResponse {

    @JsonProperty("message")
    private String message;

    @JsonProperty("success")
    private boolean success;

    @JsonProperty("result")
    private Result result;

    public boolean isSuccess() {
        return success;
    }

    /** Converts the nested result to the flattened {@link UserAccountDto}. */
    public UserAccountDto toUserAccountDto() {
        if (result == null) return null;
        return UserAccountDto.builder()
                .id(result.getId())
                .username(result.getUsername())
                .name(result.getName())
                .userEmail(result.getUserEmail())
                .status(result.isActive() ? "active" : "inactive")
                .role(result.getRole() != null ? result.getRole().getName() : null)
                .groupId(result.getGroup() != null ? result.getGroup().getId() : null)
                .groupName(result.getGroup() != null ? result.getGroup().getName() : null)
                .departmentId(result.getDept() != null ? result.getDept().getId() : null)
                .departmentName(result.getDept() != null ? result.getDept().getName() : null)
                .build();
    }

    @Data
    @NoArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Result {

        @JsonProperty("id")
        private String id;

        @JsonProperty("username")
        private String username;

        @JsonProperty("name")
        private String name;

        @JsonProperty("userEmail")
        private String userEmail;

        @JsonProperty("status")
        private NamedRef status;

        @JsonProperty("role")
        private NamedRef role;

        @JsonProperty("group")
        private NamedRef group;

        @JsonProperty("dept")
        private NamedRef dept;

        @JsonProperty("active")
        private boolean active;
    }

    @Data
    @NoArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class NamedRef {
        @JsonProperty("id")
        private String id;
        @JsonProperty("name")
        private String name;
    }
}
