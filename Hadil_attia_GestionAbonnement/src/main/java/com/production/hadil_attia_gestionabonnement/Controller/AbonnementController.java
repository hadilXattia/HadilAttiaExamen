package com.production.hadil_attia_gestionabonnement.Controller;

import com.production.hadil_attia_gestionabonnement.Entity.Abonnement;
import com.production.hadil_attia_gestionabonnement.Service.AbonnementService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Optional;

@RestController
@RequestMapping("/abonnements")
public class AbonnementController {

    private final AbonnementService abonnementService;

    public AbonnementController(AbonnementService abonnementService) {
        this.abonnementService = abonnementService;
    }

    @PostMapping
    public ResponseEntity<Abonnement> create(@RequestBody Abonnement abonnement) {
        Abonnement saved = abonnementService.save(abonnement);
        return ResponseEntity.created(URI.create("/abonnements/" + saved.getId())).body(saved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Abonnement> getById(@PathVariable Long id) {
        Optional<Abonnement> opt = abonnementService.findById(id);
        return opt.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

}
