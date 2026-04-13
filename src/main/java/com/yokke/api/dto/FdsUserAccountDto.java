package com.yokke.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Outbound user account DTO — strips password, ruleCount, userAccountRule,
 * and audit noise from the raw FDS user-account response.
 */
@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class FdsUserAccountDto {

    private String createdBy;
    private String createdDate;
    private String lastModifiedBy;
    private String lastModifiedDate;
    private String userAccountId;
    private String username;
    private String email;
    private String passwordDateChanged;
    private Boolean isPasswordSetup;
    private List<FdsRoleDto> role;
    private Boolean isLocked;
    private Boolean isPasswordExpired;
    private Boolean isDeleted;
}
