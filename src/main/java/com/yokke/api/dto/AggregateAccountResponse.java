package com.yokke.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Response envelope for the {@code /dms/aggregateaccount} endpoint.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AggregateAccountResponse {

    private List<UserAccountDto> data;
}
