package com.universite.gestion.repository;

import com.universite.gestion.model.Etudiant;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import java.util.List;
import java.util.Optional;
import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class EtudiantRepositoryTest {

    @Autowired
    private EtudiantRepository repository;

    @Test
    public void testFindByEmail() {
        Etudiant etudiant = new Etudiant();
        etudiant.setNom("Alice");
        etudiant.setEmail("alice@test.com");
        repository.save(etudiant);

        Optional<Etudiant> found = repository.findByEmail("alice@test.com");
        assertThat(found).isPresent();
        assertThat(found.get().getNom()).isEqualTo("Alice");
    }

    @Test
    public void testFindByNomContainingIgnoreCase() {
        Etudiant etudiant = new Etudiant();
        etudiant.setNom("Bob");
        etudiant.setEmail("bob@test.com");
        repository.save(etudiant);

        List<Etudiant> found = repository.findByNomContainingIgnoreCase("bo");
        assertThat(found).hasSize(1);
        assertThat(found.get(0).getNom()).isEqualTo("Bob");
    }

    @Test
    public void testDeleteByIdThenFindAllEmpty() {
        Etudiant etudiant = new Etudiant();
        etudiant.setNom("Charlie");
        etudiant.setEmail("charlie@test.com");
        repository.save(etudiant);
        
        repository.deleteById(etudiant.getId());
        
        List<Etudiant> all = repository.findAll();
        assertThat(all).isEmpty();
    }
}
