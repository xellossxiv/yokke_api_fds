package com.yokke.api.service.impl;

import com.yokke.api.dto.UserAccountDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.*;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserAccountServiceImplTest {

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private UserAccountServiceImpl service;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(service, "baseUrl", "https://192.168.1.10");
        ReflectionTestUtils.setField(service, "userAccountPath", "/dms/user/user-account");
        ReflectionTestUtils.setField(service, "authToken", "");
    }

    @Test
    void getAllUsers_shouldReturnListOfUsers() {
        // Arrange
        UserAccountDto user1 = new UserAccountDto();
        user1.setId("1");
        user1.setUsername("john.doe");
        user1.setFullName("John Doe");

        UserAccountDto user2 = new UserAccountDto();
        user2.setId("2");
        user2.setUsername("jane.smith");
        user2.setFullName("Jane Smith");

        UserAccountDto[] mockArray = {user1, user2};
        ResponseEntity<UserAccountDto[]> mockResponse =
                new ResponseEntity<>(mockArray, HttpStatus.OK);

        when(restTemplate.exchange(
                anyString(),
                eq(HttpMethod.GET),
                any(HttpEntity.class),
                eq(UserAccountDto[].class)
        )).thenReturn(mockResponse);

        // Act
        List<UserAccountDto> result = service.getAllUsers();

        // Assert
        assertThat(result).hasSize(2);
        assertThat(result.get(0).getUsername()).isEqualTo("john.doe");
        assertThat(result.get(1).getUsername()).isEqualTo("jane.smith");
    }

    @Test
    void getAllUsers_whenEmptyBody_shouldReturnEmptyList() {
        ResponseEntity<UserAccountDto[]> emptyResponse =
                new ResponseEntity<>(null, HttpStatus.OK);

        when(restTemplate.exchange(
                anyString(),
                eq(HttpMethod.GET),
                any(HttpEntity.class),
                eq(UserAccountDto[].class)
        )).thenReturn(emptyResponse);

        List<UserAccountDto> result = service.getAllUsers();

        assertThat(result).isEmpty();
    }

    @Test
    void getUserById_shouldReturnUser() {
        UserAccountDto user = new UserAccountDto();
        user.setId("42");
        user.setUsername("admin");
        user.setEmail("admin@company.com");

        ResponseEntity<UserAccountDto> mockResponse =
                new ResponseEntity<>(user, HttpStatus.OK);

        when(restTemplate.exchange(
                anyString(),
                eq(HttpMethod.GET),
                any(HttpEntity.class),
                eq(UserAccountDto.class)
        )).thenReturn(mockResponse);

        UserAccountDto result = service.getUserById("42");

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo("42");
        assertThat(result.getUsername()).isEqualTo("admin");
    }
}
