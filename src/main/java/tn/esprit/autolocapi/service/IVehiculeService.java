package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.Vehicule;

import tn.esprit.autolocapi.domain.CategorieVehicule;
import tn.esprit.autolocapi.domain.StatutVehicule;
import java.math.BigDecimal;

import java.util.List;

public interface IVehiculeService {
    Vehicule ajouterVehicule(Vehicule vehicule);
    Vehicule modifierVehicule(Vehicule vehicule);
    Vehicule afficherVehiculeById(Long id);
    List<Vehicule> afficherAllVehicule();
    void supprimerVehicule(Long id);

    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    List<Vehicule> rechercherParMarque(String marque);
    List<Vehicule> rechercherParCategorie(CategorieVehicule categorie);
    List<Vehicule> rechercherParStatut(StatutVehicule statut);
    List<Vehicule> rechercherMarqueContenant(String chaine);
    List<Vehicule> rechercherModeleCommencantPar(String prefixe);
    List<Vehicule> rechercherTarifSuperieurA(BigDecimal tarif);
    List<Vehicule> rechercherTarifInferieurA(BigDecimal tarif);
    List<Vehicule> rechercherTarifSuperieurOuEgalA(BigDecimal tarif);
    List<Vehicule> rechercherParMarqueEtStatut(String marque, StatutVehicule statut);
    List<Vehicule> rechercherParDeuxCategories(CategorieVehicule c1, CategorieVehicule c2);
    List<Vehicule> rechercherParMarqueEtTarifInferieurA(String marque, BigDecimal tarif);
    List<Vehicule> afficherDisponiblesTarifCroissant();
    List<Vehicule> afficherTousTarifDecroissant();
}