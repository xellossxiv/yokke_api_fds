package com.yokke.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Represents a single employee / user account returned by the DMS API.
 *
 * Fields are mapped from the DMS JSON response.
 * {@code @JsonIgnoreProperties(ignoreUnknown = true)} ensures that extra
 * fields returned by the remote API never break deserialization.
 */
@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class UserAccountDto {

    /** Unique account ID in the DMS system */
    @JsonProperty("id")
    private String id;

    /** Employee username / login name */
    @JsonProperty("username")
    private String username;

    /** Employee full name */
    @JsonProperty("fullName")
    private String fullName;

    /** Employee code / NIP */
    @JsonProperty("employeeCode")
    private String employeeCode;

    /** Email address */
    @JsonProperty("email")
    private String email;

    /** Phone / mobile number */
    @JsonProperty("phone")
    private String phone;

    /** Department name */
    @JsonProperty("department")
    private String department;

    /** Job position / title */
    @JsonProperty("position")
    private String position;

    /** Role in the system (e.g. ADMIN, USER) */
    @JsonProperty("role")
    private String role;

    /** Whether the account is currently active */
    @JsonProperty("isActive")
    private Boolean isActive;

    /** Account creation timestamp (ISO-8601 string) */
    @JsonProperty("createdAt")
    private String createdAt;

    /** Last updated timestamp (ISO-8601 string) */
    @JsonProperty("updatedAt")
    private String updatedAt;
}
