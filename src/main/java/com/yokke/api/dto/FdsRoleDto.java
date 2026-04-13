package com.yokke.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Outbound role DTO — strips audit fields and privilege list from the raw FDS role.
 */
@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class FdsRoleDto {

    private String roleId;
    private String roleName;
    private String roleCode;
    private String roleDescription;
}
