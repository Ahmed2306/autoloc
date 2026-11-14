package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.Paiement;

import java.util.List;

public interface IPaiementService {
    Paiement ajouterPaiement(Paiement paiement);
    Paiement modifierPaiement(Paiement paiement);
    Paiement afficherPaiementById(Long id);
    List<Paiement> afficherAllPaiement();
    void supprimerPaiement(Long id);
}
