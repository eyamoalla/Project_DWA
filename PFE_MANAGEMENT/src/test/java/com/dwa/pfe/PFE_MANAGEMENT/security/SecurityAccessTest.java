package com.dwa.pfe.PFE_MANAGEMENT.security;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;
import org.junit.jupiter.api.Test;

@SpringBootTest
@AutoConfigureMockMvc
class SecurityAccessTest {
    @Autowired
    MockMvc mockMvc;

    @Test
    @WithMockUser(roles = "ETUDIANT")
    void etudiantRefuseSurAdmin() throws Exception {
        mockMvc.perform(get("/admin/dashboard"))
                .andExpect(status().isForbidden());
    }

    @Test
    void visiteurRedirigeVersLogin() throws Exception {
        mockMvc.perform(get("/admin/dashboard"))
                .andExpect(status().is3xxRedirection());
    }

    @Test
    @WithMockUser(roles = "ENSEIGNANT")
    void enseignantAccesDashboard() throws Exception {
        mockMvc.perform(get("/enseignant/dashboard"))
                .andExpect(status().isOk());
    }
}
