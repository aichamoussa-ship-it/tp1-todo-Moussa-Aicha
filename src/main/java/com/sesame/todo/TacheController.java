package com.sesame.todo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/taches")
public class TacheController {

    // Liste des tâches en mémoire
    private final List<Tache> taches = new ArrayList<>();

    // Compteur pour les nouveaux identifiants
    private Long compteur = 3L;

    // Constructeur : deux tâches initiales
    public TacheController() {
        taches.add(new Tache(1L, "Lire le chapitre 4", false));
        taches.add(new Tache(2L, "Faire les exercices", true));
    }

    // Méthode privée pour chercher une tâche par son ID
    private Tache chercher(Long id) {
        for (Tache tache : taches) {
            if (tache.getId().equals(id)) {
                return tache;
            }
        }
        return null;
    }

    // 1. GET : lister toutes les tâches
    @GetMapping
    public ResponseEntity<List<Tache>> lister() {
        return ResponseEntity.ok(taches);
    }

    // 2. GET : chercher une tâche par ID
    @GetMapping("/{id}")
    public ResponseEntity<Tache> lire(@PathVariable Long id) {

        Tache tache = chercher(id);

        if (tache == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(tache);
    }

    // 3. POST : créer une nouvelle tâche
    @PostMapping
    public ResponseEntity<Tache> creer(@RequestBody Tache nouvelleTache) {

        nouvelleTache.setId(compteur);
        compteur++;

        taches.add(nouvelleTache);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(nouvelleTache);
    }

    // 4. PUT : modifier une tâche
    @PutMapping("/{id}")
    public ResponseEntity<Tache> modifier(
            @PathVariable Long id,
            @RequestBody Tache tacheModifiee) {

        Tache tache = chercher(id);

        if (tache == null) {
            return ResponseEntity.notFound().build();
        }

        tache.setTitre(tacheModifiee.getTitre());
        tache.setTerminee(tacheModifiee.isTerminee());

        return ResponseEntity.ok(tache);
    }

    // 5. DELETE : supprimer une tâche
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {

        Tache tache = chercher(id);

        if (tache == null) {
            return ResponseEntity.notFound().build();
        }

        taches.remove(tache);

        return ResponseEntity.noContent().build();
    }
}