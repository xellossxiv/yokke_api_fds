package com.yokke.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Top-level wrapper returned by the DMS {@code /dms/user} endpoint.
 *
 * <pre>
 * {
 *   "message": "success",
 *   "success": true,
 *   "result": {
 *     "data": [ ... ],
 *     "result": { pagination }
 *   }
 * }
 * </pre>
 */
@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class DmsUserListApiResponse {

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
        private List<DmsRawUserDto> data;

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
}
