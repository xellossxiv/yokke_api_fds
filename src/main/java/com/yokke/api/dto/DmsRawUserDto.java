package com.yokke.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Raw user object as returned by the DMS {@code /dms/user} endpoint,
 * with nested status / role / group / dept objects.
 */
@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class DmsRawUserDto {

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

    /** Converts this raw object to the flattened {@link UserAccountDto}. */
    public UserAccountDto toUserAccountDto() {
        return UserAccountDto.builder()
                .id(id)
                .username(username)
                .name(name)
                .userEmail(userEmail)
                .status(status != null ? status.getName() : null)
                .role(role != null ? role.getName() : null)
                .groupId(group != null ? group.getId() : null)
                .groupName(group != null ? group.getName() : null)
                .departmentId(dept != null ? dept.getId() : null)
                .departmentName(dept != null ? dept.getName() : null)
                .build();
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
