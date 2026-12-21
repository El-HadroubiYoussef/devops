package com.universite.gestion;

import com.universite.gestion.model.Etudiant;
import com.universite.gestion.repository.EtudiantRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class EtudiantControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EtudiantRepository repository;

    @Test
    void testListerEtudiants() throws Exception {
        mockMvc.perform(get("/api/etudiants"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }

    @Test
    void testCreerEtudiant() throws Exception {
        String etudiantJson = """
                {
                    "nom": "Jean Dupont",
                    "email": "jean.dupont@example.com"
                }
                """;

        mockMvc.perform(post("/api/etudiants")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(etudiantJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nom").value("Jean Dupont"))
                .andExpect(jsonPath("$.email").value("jean.dupont@example.com"));
    }
}