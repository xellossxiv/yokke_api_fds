package com.yokke.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Unified item returned by {@code GET /dms/aggregategroup}.
 * <p>
 * Items sourced from {@code /dms/role} have {@code type = "role"}.
 * Items sourced from {@code /dms/group-dept} have {@code type = "group"}.
 * Fields that do not apply to a given type are omitted (null-excluded).
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GroupAggregationItemDto {

    /** Item type: {@code "role"} or {@code "group"} */
    private String type;

    // ── Fields common to both ────────────────────────────────────────────── //

    private String id;
    private String name;
    private String description;

    // ── Group-dept only fields ────────────────────────────────────────────── //

    private String createBy;
    private String createDate;
    private String updateBy;
    private String updateDate;
    private StatusRef status;
    private NamedRef group;
    private NamedRef dept;
    private String undoId;

    // ── Nested types ─────────────────────────────────────────────────────── //

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class StatusRef {
        private String id;
        private String name;
        private String description;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class NamedRef {
        private String id;
        private String name;
    }
}
