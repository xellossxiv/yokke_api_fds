package com.yokke.api.service.impl;

import com.yokke.api.dto.CreateUserRequest;
import com.yokke.api.dto.DmsCreateUserApiResponse;
import com.yokke.api.dto.DmsGroupDeptApiResponse;
import com.yokke.api.dto.DmsRoleApiResponse;
import com.yokke.api.dto.DmsUserDetailApiResponse;
import com.yokke.api.dto.DmsUserListApiResponse;
import com.yokke.api.dto.GroupAggregationItemDto;
import com.yokke.api.dto.LoginRequest;
import com.yokke.api.dto.LoginResponse;
import com.yokke.api.dto.UserAccountDto;
import com.yokke.api.service.DmsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.List;

/**
 * Implements DMS UAT operations:
 * <ol>
 *   <li>POST {@code /dms/auth/login} to obtain a bearer token.</li>
 *   <li>GET  {@code /dms/user} using that token to fetch all users.</li>
 * </ol>
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DmsServiceImpl implements DmsService {

    private final RestTemplate restTemplate;

    @Value("${dms-uat.base-url}")
    private String baseUrl;

    @Value("${dms-uat.auth.login-path}")
    private String loginPath;

    @Value("${dms-uat.auth.username}")
    private String username;

    @Value("${dms-uat.auth.password}")
    private String password;

    @Value("${dms-uat.user-path}")
    private String userPath;

    @Value("${dms-uat.user-create-path}")
    private String userCreatePath;

    @Value("${dms-uat.user-update-path}")
    private String userUpdatePath;

    @Value("${dms-uat.user-detail-path}")
    private String userDetailPath;

    @Value("${dms-uat.role-path}")
    private String rolePath;

    @Value("${dms-uat.group-dept-path}")
    private String groupDeptPath;

    // ------------------------------------------------------------------ //

    @Override
    public LoginResponse testConnection() {
        String url = baseUrl + loginPath;
        log.info("testConnection → POST {}", url);

        HttpEntity<LoginRequest> request = buildLoginRequest();
        ResponseEntity<LoginResponse> response = restTemplate.exchange(
                url, HttpMethod.POST, request, LoginResponse.class);

        LoginResponse body = response.getBody();
        log.info("testConnection result → success={}", body != null && body.isSuccess());
        return body;
    }

    @Override
    public List<UserAccountDto> aggregateAccount() {
        // Step 1 – get token
        String token = fetchToken();

        // Step 2 – use token to get all users
        String url = baseUrl + userPath;
        log.info("aggregateAccount → GET {}", url);

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        headers.setBearerAuth(token);

        ResponseEntity<DmsUserListApiResponse> response = restTemplate.exchange(
                url, HttpMethod.GET, new HttpEntity<>(headers), DmsUserListApiResponse.class);

        DmsUserListApiResponse body = response.getBody();
        if (body == null || body.getResult() == null || body.getResult().getData() == null) {
            log.warn("aggregateAccount: DMS returned an empty body");
            return Collections.emptyList();
        }

        List<UserAccountDto> users = body.getResult().getData().stream()
                .map(raw -> raw.toUserAccountDto())
                .toList();

        log.info("aggregateAccount: received {} user(s)", users.size());
        return users;
    }

    @Override
    public UserAccountDto createUser(CreateUserRequest request) {
        String token = fetchToken();

        String url = baseUrl + userCreatePath;
        log.info("createUser → POST {}", url);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        headers.setBearerAuth(token);

        ResponseEntity<DmsCreateUserApiResponse> response = restTemplate.exchange(
                url, HttpMethod.POST, new HttpEntity<>(request, headers), DmsCreateUserApiResponse.class);

        DmsCreateUserApiResponse body = response.getBody();
        if (body == null || !body.isSuccess()) {
            String msg = body != null ? body.getMessage() : "No response from DMS";
            throw new IllegalStateException("DMS create user failed: " + msg);
        }

        UserAccountDto dto = body.toUserAccountDto();
        log.info("createUser: created user id={}", dto != null ? dto.getId() : "null");
        return dto;
    }

    @Override
    public UserAccountDto updateUser(CreateUserRequest request) {
        String token = fetchToken();

        String url = baseUrl + userUpdatePath;
        log.info("updateUser → POST {}", url);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        headers.setBearerAuth(token);

        ResponseEntity<DmsCreateUserApiResponse> response = restTemplate.exchange(
                url, HttpMethod.POST, new HttpEntity<>(request, headers), DmsCreateUserApiResponse.class);

        DmsCreateUserApiResponse body = response.getBody();
        if (body == null || !body.isSuccess()) {
            String msg = body != null ? body.getMessage() : "No response from DMS";
            throw new IllegalStateException("DMS update user failed: " + msg);
        }

        UserAccountDto dto = body.toUserAccountDto();
        log.info("updateUser: updated user id={}", dto != null ? dto.getId() : "null");
        return dto;
    }

    @Override
    public UserAccountDto getUserById(String userId) {
        String token = fetchToken();

        String url = baseUrl + userDetailPath + "/" + userId.trim();
        log.info("getUserById → GET {}", url);

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        headers.setBearerAuth(token);

        ResponseEntity<DmsUserDetailApiResponse> response = restTemplate.exchange(
                url, HttpMethod.GET, new HttpEntity<>(headers), DmsUserDetailApiResponse.class);

        DmsUserDetailApiResponse body = response.getBody();
        if (body == null || !body.isSuccess()) {
            String msg = body != null ? body.getMessage() : "No response from DMS";
            throw new IllegalStateException("DMS get user failed: " + msg);
        }

        UserAccountDto dto = body.toUserAccountDto();
        log.info("getUserById: found user id={}", userId);
        return dto;
    }

    @Override
    public List<GroupAggregationItemDto> aggregateGroup() {
        String token = fetchToken();

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        headers.setBearerAuth(token);
        HttpEntity<Void> requestEntity = new HttpEntity<>(headers);

        // Fetch roles
        String roleUrl = baseUrl + rolePath;
        log.info("aggregateGroup → GET {}", roleUrl);
        ResponseEntity<DmsRoleApiResponse> roleResponse = restTemplate.exchange(
                roleUrl, HttpMethod.GET, requestEntity, DmsRoleApiResponse.class);

        // Fetch group-depts
        String groupDeptUrl = baseUrl + groupDeptPath;
        log.info("aggregateGroup → GET {}", groupDeptUrl);
        ResponseEntity<DmsGroupDeptApiResponse> groupDeptResponse = restTemplate.exchange(
                groupDeptUrl, HttpMethod.GET, requestEntity, DmsGroupDeptApiResponse.class);

        // Map roles → type="role"
        DmsRoleApiResponse roleBody = roleResponse.getBody();
        List<GroupAggregationItemDto> roleItems = (roleBody != null
                && roleBody.getResult() != null
                && roleBody.getResult().getData() != null)
                ? roleBody.getResult().getData().stream()
                        .map(r -> GroupAggregationItemDto.builder()
                                .type("role")
                                .id(r.getId())
                                .name(r.getName())
                                .description(r.getDescription())
                                .build())
                        .toList()
                : Collections.emptyList();

        // Map group-depts → type="group"
        DmsGroupDeptApiResponse groupDeptBody = groupDeptResponse.getBody();
        List<GroupAggregationItemDto> groupItems = (groupDeptBody != null
                && groupDeptBody.getResult() != null
                && groupDeptBody.getResult().getData() != null)
                ? groupDeptBody.getResult().getData().stream()
                        .map(g -> GroupAggregationItemDto.builder()
                                .type("group")
                                .id(g.getId())
                                .name(buildGroupName(g.getGroup(), g.getDept()))
                                .description(g.getDescription())
                                .createBy(g.getCreateBy())
                                .createDate(g.getCreateDate())
                                .updateBy(g.getUpdateBy())
                                .updateDate(g.getUpdateDate())
                                .undoId(g.getUndoId())
                                .status(g.getStatus() != null
                                        ? new GroupAggregationItemDto.StatusRef(
                                                g.getStatus().getId(),
                                                g.getStatus().getName(),
                                                g.getStatus().getDescription())
                                        : null)
                                .group(g.getGroup() != null
                                        ? new GroupAggregationItemDto.NamedRef(
                                                g.getGroup().getId(),
                                                g.getGroup().getName())
                                        : null)
                                .dept(g.getDept() != null
                                        ? new GroupAggregationItemDto.NamedRef(
                                                g.getDept().getId(),
                                                g.getDept().getName())
                                        : null)
                                .build())
                        .toList()
                : Collections.emptyList();

        // Merge: roles first, then group-depts
        List<GroupAggregationItemDto> merged = new java.util.ArrayList<>();
        merged.addAll(roleItems);
        merged.addAll(groupItems);

        log.info("aggregateGroup: {} role(s), {} group-dept(s), {} total",
                roleItems.size(), groupItems.size(), merged.size());
        return merged;
    }

    // ------------------------------------------------------------------ //
    //  Private helpers
    // ------------------------------------------------------------------ //

    /**
     * Calls the login endpoint and extracts the bearer token from the response.
     *
     * @return the token string
     * @throws IllegalStateException if the login fails or the token is absent
     */
    private String fetchToken() {
        LoginResponse loginResponse = testConnection();

        if (loginResponse == null || !loginResponse.isSuccess()) {
            throw new IllegalStateException("DMS login failed: " +
                    (loginResponse != null ? loginResponse.getMessage() : "null response"));
        }

        LoginResponse.Result result = loginResponse.getResult();
        if (result == null || result.getToken() == null || result.getToken().isBlank()) {
            throw new IllegalStateException("DMS login succeeded but token was absent in response");
        }

        log.debug("fetchToken: token obtained successfully");
        return result.getToken();
    }

    /**
     * Builds the display name for a group-dept item: "{groupName} - {deptName}".
     * Falls back gracefully if either part is absent.
     */
    private String buildGroupName(DmsGroupDeptApiResponse.NamedRef group,
                                  DmsGroupDeptApiResponse.NamedRef dept) {
        String groupName = (group != null && group.getName() != null) ? group.getName() : "";
        String deptName  = (dept  != null && dept.getName()  != null) ? dept.getName()  : "";
        if (groupName.isBlank() && deptName.isBlank()) return null;
        if (groupName.isBlank()) return deptName;
        if (deptName.isBlank())  return groupName;
        return groupName + " - " + deptName;
    }

    /**
     * Builds an {@link HttpEntity} for the login POST request.
     */
    private HttpEntity<LoginRequest> buildLoginRequest() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        return new HttpEntity<>(new LoginRequest(username, password), headers);
    }
}
