package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.Equipement;

import java.util.List;

public interface IEquipementService {
    Equipement ajouterEquipement(Equipement equipement);
    Equipement modifierEquipement(Equipement equipement);
    Equipement afficherEquipementById(Long id);
    List<Equipement> afficherAllEquipement();
    void supprimerEquipement(Long id);
}
