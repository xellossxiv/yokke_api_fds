package com.yokke.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class DmsGroupDeptApiResponse {

    @JsonProperty("message")
    private String message;

    @JsonProperty("success")
    private boolean success;

    @JsonProperty("result")
    private Result result;

    @Data
    @NoArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Result {

        @JsonProperty("data")
        private List<GroupDeptData> data;

        @JsonProperty("result")
        private Pagination pagination;
    }

    @Data
    @NoArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Pagination {

        @JsonProperty("totalPages")
        private int totalPages;

        @JsonProperty("totalElements")
        private long totalElements;

        @JsonProperty("page")
        private int page;

        @JsonProperty("size")
        private int size;
    }

    @Data
    @NoArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class GroupDeptData {

        @JsonProperty("id")
        private String id;

        @JsonProperty("createBy")
        private String createBy;

        @JsonProperty("createDate")
        private String createDate;

        @JsonProperty("updateBy")
        private String updateBy;

        @JsonProperty("updateDate")
        private String updateDate;

        @JsonProperty("status")
        private StatusRef status;

        @JsonProperty("group")
        private NamedRef group;

        @JsonProperty("dept")
        private NamedRef dept;

        @JsonProperty("description")
        private String description;

        @JsonProperty("undoId")
        private String undoId;
    }

    @Data
    @NoArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class StatusRef {

        @JsonProperty("id")
        private String id;

        @JsonProperty("name")
        private String name;

        @JsonProperty("description")
        private String description;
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
