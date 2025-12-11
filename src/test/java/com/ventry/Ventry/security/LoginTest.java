package com.ventry.Ventry.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.Cookie;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.cookie;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class LoginTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    static class TestLoginRequest {
        public String username;
        public String password;

        public TestLoginRequest(String username, String password) {
            this.username = username;
            this.password = password;
        }
    }

    /* successful login should return 200 and set cookie */
    @Test
    void login_WithValidCredentials_ShouldSetJwtCookie() throws Exception {

        String username = "admin";
        String password = "admin";

        TestLoginRequest req = new TestLoginRequest(username, password);

        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(cookie().exists("jwtToken"))
                .andExpect(cookie().httpOnly("jwtToken", true))
                .andExpect(result ->
                        assertThat(result.getResponse().getCookie("jwtToken").getValue()).isNotBlank()
                );
    }

    /* login with invalid password must return 401 and not set a token */
    @Test
    void login_WithInvalidPassword_ShouldReturn401_AndNoCookie() throws Exception {

        TestLoginRequest req = new TestLoginRequest("admin", "wrong");

        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isUnauthorized())
                .andExpect(cookie().doesNotExist("jwtToken"));
    }

    /* after login user can access protected endpoint */
    @Test
    void login_ThenAccessProtectedEndpoint_ShouldReturn200() throws Exception {

        TestLoginRequest req = new TestLoginRequest("admin", "admin");

        var loginResult = mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andReturn();

        Cookie jwt = loginResult.getResponse().getCookie("jwtToken");
        assertThat(jwt).isNotNull();

        mockMvc.perform(get("/bookings").cookie(jwt))
                .andExpect(status().isOk());
    }
}
