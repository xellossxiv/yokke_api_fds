package com.yokke.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

/**
 * Outbound response for GET /fds/aggregateaccount — all user accounts collected
 * across all FDS pages, returned as a single flat list.
 */
@Data
@AllArgsConstructor
public class FdsAggregateAccountResponse {

    private List<FdsUserAccountDto> content;
}
