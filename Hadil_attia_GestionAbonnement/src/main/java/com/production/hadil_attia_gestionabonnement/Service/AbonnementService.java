package com.production.hadil_attia_gestionabonnement.Service;

import com.production.hadil_attia_gestionabonnement.Entity.Abonnement;
import com.production.hadil_attia_gestionabonnement.Repository.AbonnementRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AbonnementService {

    private final AbonnementRepository abonnementRepository;

    public AbonnementService(AbonnementRepository abonnementRepository) {
        this.abonnementRepository = abonnementRepository;
    }

    // Enregistre un nouvel abonnement
    public Abonnement save(Abonnement abonnement) {
        return abonnementRepository.save(abonnement);
    }

    // Cherche un abonnement par id et retourne Optional
    public Optional<Abonnement> findById(Long id) {
        Optional<Abonnement> opt = abonnementRepository.findById(id);
        return opt;
    }

}
