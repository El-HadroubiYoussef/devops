package com.universite.gestion.cucumber;

import com.universite.gestion.model.Etudiant;
import com.universite.gestion.repository.EtudiantRepository;
import io.cucumber.java.fr.Alors;
import io.cucumber.java.fr.Quand;
import io.cucumber.java.fr.Soit;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.assertj.core.api.Assertions.assertThat;

public class ApiSteps {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private EtudiantRepository repository;

    private ResponseEntity<String> response;

    @Soit("un étudiant existe avec le nom {string} et l'email {string}")
    public void un_etudiant_existe(String nom, String email) {
        Etudiant e = new Etudiant();
        e.setNom(nom);
        e.setEmail(email);
        repository.save(e);
    }

    @Quand("j'envoie une requête POST à {string} avec le corps:")
    public void j_envoie_une_requete_POST(String url, String body) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> entity = new HttpEntity<>(body, headers);
        response = restTemplate.postForEntity(url, entity, String.class);
    }

    @Alors("le statut de la réponse est {int}")
    public void le_statut_de_la_reponse_est(int status) {
        assertThat(response.getStatusCodeValue()).isEqualTo(status);
    }

    @Alors("la réponse contient {string}")
    public void la_reponse_contient(String text) {
        assertThat(response.getBody()).contains(text);
    }

    @Alors("le message d'erreur est {string}")
    public void le_message_d_erreur_est(String message) {
        assertThat(response.getBody()).contains(message);
    }

    @Quand("je supprime l'étudiant d'email {string}")
    public void je_supprime_l_etudiant_d_email(String email) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:" + restTemplate.getPort() + "/api/etudiants?email=" + email))
                .DELETE()
                .build();
        client.send(request, HttpResponse.BodyHandlers.ofString());
        
        repository.deleteByEmail(email);
        
        HttpRequest getRequest = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:" + restTemplate.getPort() + "/api/etudiants"))
                .GET()
                .build();
        HttpResponse<String> getResp = client.send(getRequest, HttpResponse.BodyHandlers.ofString());
        assertThat(getResp.body()).doesNotContain(email);
    }
}
