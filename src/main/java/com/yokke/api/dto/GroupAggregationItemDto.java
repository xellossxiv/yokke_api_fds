package com.yokke.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Unified item returned by {@code GET /dms/aggregategroup}.
 * <p>
 * Items sourced from {@code /dms/role} have {@code type = "role"}.
 * Items sourced from {@code /dms/group-dept} have {@code type = "group"}.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GroupAggregationItemDto {

    @JsonProperty("id")
    private String id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("type")
    private String type;

    @JsonProperty("groupId")
    private String groupId;

    @JsonProperty("groupName")
    private String groupName;

    @JsonProperty("departmentId")
    private String departmentId;

    @JsonProperty("departmentName")
    private String departmentName;
}
