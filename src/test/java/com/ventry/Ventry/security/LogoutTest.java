package com.ventry.Ventry.security;

import jakarta.servlet.http.Cookie;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.cookie;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class LogoutTest {

    @Autowired
    private MockMvc mockMvc;

    /* a logged-out user can access the landing page */
    @Test
    void landingPageWithoutCookie_ShouldBeAnonymous() throws Exception {

        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(result ->
                        assertNull(SecurityContextHolder.getContext().getAuthentication())
                );
    }

    /* a logged-out user can not access a site with permissions */
    @Test
    void securedEndpointWithoutCookie_ShouldReturn401() throws Exception {

        mockMvc.perform(get("/bookings"))
                .andExpect(status().isUnauthorized());
    }

    /* when no cookie is sent, the server must not set a token */
    @Test
    void noJwtCookieSent_ServerMustNotSetJwtCookie() throws Exception {

        mockMvc.perform(get("/bookings"))
                .andExpect(status().isUnauthorized())
                .andExpect(cookie().doesNotExist("jwtToken"));
    }

    /* invalid token must not authenticate the user */
    @Test
    void invalidJwtCookie_ShouldReturn401() throws Exception {

        Cookie invalid = new Cookie("jwtToken", "THIS_IS_NOT_A_REAL_TOKEN");

        mockMvc.perform(get("/bookings").cookie(invalid))
                .andExpect(status().isUnauthorized());
    }

    /* wrong cookie name must be ignored */
    @Test
    void wrongCookieName_ShouldBeTreatedAsLoggedOut() throws Exception {

        Cookie wrong = new Cookie("token", "whatever");

        mockMvc.perform(get("/bookings").cookie(wrong))
                .andExpect(status().isUnauthorized());
    }

    /* landing page must not set a new token and do not lead to automatic login */
    @Test
    void landingPageMustNotSetJwtCookie() throws Exception {

        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(cookie().doesNotExist("jwtToken"));
    }
}
