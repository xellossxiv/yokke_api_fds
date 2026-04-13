package com.yokke.api.service;

import com.yokke.api.dto.FdsAggregateAccountResponse;

import java.util.List;

public interface FdsService {

    List<String> testConnection();

    FdsAggregateAccountResponse aggregateAccount();
}
