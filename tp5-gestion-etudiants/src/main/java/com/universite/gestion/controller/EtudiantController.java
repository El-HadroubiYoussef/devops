package com.universite.gestion.controller;
import com.universite.gestion.model.Etudiant;
import com.universite.gestion.repository.EtudiantRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/etudiants")
public class EtudiantController {
    private final EtudiantRepository repository;

    public EtudiantController(EtudiantRepository repository) {
        this.repository = repository;
    }

    // 1. READ: afficher tous les etudiants
    @GetMapping
    public List<Etudiant> lister() {
        return repository.findAll();
    }

    // 2. READ: afficher un etudiant par son identifiant
    @GetMapping("/{id}")
    public ResponseEntity<Etudiant> chercher(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 3. CREATE: ajouter un etudiant (COMPLETION DU PDF)
    @PostMapping
    public Etudiant creer(@RequestBody Etudiant etudiant) {
        return repository.save(etudiant);
    }

    // 4. UPDATE: mettre a jour un etudiant (COMPLETION DU PDF)
    @PutMapping("/{id}")
    public ResponseEntity<Etudiant> mettreAJour(@PathVariable Long id, @RequestBody Etudiant details) {
        return repository.findById(id).map(etudiant -> {
            etudiant.setNom(details.getNom());
            etudiant.setEmail(details.getEmail());
            return ResponseEntity.ok(repository.save(etudiant));
        }).orElse(ResponseEntity.notFound().build());
    }

    // 5. DELETE: supprimer un etudiant (COMPLETION DU PDF)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
