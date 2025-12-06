package com.production.hadil_attia_gestionabonnement.Repository;

import com.production.hadil_attia_gestionabonnement.Entity.Abonnement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AbonnementRepository extends JpaRepository<Abonnement, Long> {

}

