package com.legalassist.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.legalassist.model.Case;
import com.legalassist.model.User;
import com.legalassist.payload.request.CaseRequest;
import com.legalassist.payload.request.CaseUpdateRequest;
import com.legalassist.security.services.UserDetailsImpl;
import com.legalassist.service.CaseService;
import com.legalassist.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class CaseControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CaseService caseService;

    @MockBean
    private UserService userService;

    @Autowired
    private ObjectMapper objectMapper;

    private User testUser;
    private Case testCase;
    private UserDetailsImpl userDetails;

    @BeforeEach
    public void setup() {
        // Setup test user
        testUser = new User();
        testUser.setId(1L);
        testUser.setUsername("testuser");
        testUser.setEmail("test@example.com");
        testUser.setFullName("Test User");

        // Setup test case
        testCase = new Case("Test Case", "Test Description", "FAMILY_LAW", testUser);
        testCase.setId(1L);
        testCase.setStatus("OPEN");

        // Setup user details for authentication
        userDetails = new UserDetailsImpl(
                1L,
                "testuser",
                "test@example.com",
                "Test User",
                "password",
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER"))
        );

        // Setup authentication
        Authentication authentication = new UsernamePasswordAuthenticationToken(
                userDetails, null, userDetails.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // Setup mock responses
        when(userService.getUserById(anyLong())).thenReturn(testUser);
        when(caseService.createCase(any(User.class), anyString(), anyString(), anyString())).thenReturn(testCase);
        when(caseService.getCaseById(anyLong())).thenReturn(testCase);
        
        List<String> caseTypes = Arrays.asList("FAMILY_LAW", "CRIMINAL_DEFENSE", "CIVIL_LITIGATION");
        when(caseService.getAvailableCaseTypes()).thenReturn(caseTypes);
        
        List<Case> cases = new ArrayList<>();
        cases.add(testCase);
        when(caseService.getUserCases(any(User.class))).thenReturn(cases);
    }

    @Test
    public void testGetCaseTypes() throws Exception {
        mockMvc.perform(get("/api/cases/types"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0]").value("FAMILY_LAW"))
                .andExpect(jsonPath("$[1]").value("CRIMINAL_DEFENSE"))
                .andExpect(jsonPath("$[2]").value("CIVIL_LITIGATION"));
    }

    @Test
    public void testCreateCase() throws Exception {
        CaseRequest caseRequest = new CaseRequest();
        caseRequest.setTitle("Test Case");
        caseRequest.setDescription("Test Description");
        caseRequest.setCaseType("FAMILY_LAW");

        mockMvc.perform(post("/api/cases")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(caseRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Test Case"))
                .andExpect(jsonPath("$.description").value("Test Description"))
                .andExpect(jsonPath("$.caseType").value("FAMILY_LAW"))
                .andExpect(jsonPath("$.status").value("OPEN"));
    }

    @Test
    public void testGetUserCases() throws Exception {
        mockMvc.perform(get("/api/cases"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Test Case"))
                .andExpect(jsonPath("$[0].description").value("Test Description"))
                .andExpect(jsonPath("$[0].caseType").value("FAMILY_LAW"));
    }

    @Test
    public void testGetCaseById() throws Exception {
        mockMvc.perform(get("/api/cases/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Test Case"))
                .andExpect(jsonPath("$.description").value("Test Description"))
                .andExpect(jsonPath("$.caseType").value("FAMILY_LAW"));
    }

    @Test
    public void testAddCaseUpdate() throws Exception {
        CaseUpdateRequest updateRequest = new CaseUpdateRequest();
        updateRequest.setContent("Test update content");
        updateRequest.setUpdateType("NOTE");

        mockMvc.perform(post("/api/cases/1/updates")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updateRequest)))
                .andExpect(status().isOk());
    }
}