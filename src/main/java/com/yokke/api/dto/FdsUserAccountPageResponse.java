package com.yokke.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Maps the paged response from the FDS /fds/api/user-account endpoint.
 * Only the fields needed for aggregation are mapped; everything else is ignored.
 */
@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class FdsUserAccountPageResponse {

    private List<FdsUserAccountDto> content;
    private int totalPages;
}
