package tn.esprit.autolocapi.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocapi.domain.Vehicule;
import tn.esprit.autolocapi.service.IVehiculeService;
import tn.esprit.autolocapi.domain.CategorieVehicule;
import tn.esprit.autolocapi.domain.StatutVehicule;
import java.math.BigDecimal;
import java.util.List;

@RestController
@AllArgsConstructor
public class VehiculeController {
    private final IVehiculeService vehiculeService;

    @GetMapping("/afficherTousVehicules")
    public List<Vehicule> getAllVehicule() {
        return vehiculeService.afficherAllVehicule();
    }

    @PostMapping("/ajouterVehicule")
    public Vehicule ajouterVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.ajouterVehicule(vehicule);
    }

    @PutMapping("/modifierVehicule")
    public Vehicule modifierVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.modifierVehicule(vehicule);
    }

    @GetMapping("/afficherVehicule/{id}")
    public Vehicule afficherVehicule(@PathVariable Long id) {
        return vehiculeService.afficherVehiculeById(id);
    }

    @DeleteMapping("/supprimerVehicule/{id}")
    public void supprimerVehicule(@PathVariable Long id) {
        vehiculeService.supprimerVehicule(id);
    }

    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    @GetMapping("/vehicules/marque/{marque}")                       // 1
    public List<Vehicule> parMarque(@PathVariable String marque) {
        return vehiculeService.rechercherParMarque(marque);
    }

    @GetMapping("/vehicules/categorie/{categorie}")                 // 2
    public List<Vehicule> parCategorie(@PathVariable CategorieVehicule categorie) {
        return vehiculeService.rechercherParCategorie(categorie);
    }

    @GetMapping("/vehicules/disponibles")                           // 3
    public List<Vehicule> disponibles() {
        return vehiculeService.rechercherParStatut(StatutVehicule.DISPONIBLE);
    }

    @GetMapping("/vehicules/marque-contient")                       // 5
    public List<Vehicule> marqueContient(@RequestParam String chaine) {
        return vehiculeService.rechercherMarqueContenant(chaine);
    }

    @GetMapping("/vehicules/modele-commence")                       // 6
    public List<Vehicule> modeleCommence(@RequestParam String prefixe) {
        return vehiculeService.rechercherModeleCommencantPar(prefixe);
    }

    @GetMapping("/vehicules/tarif-superieur")                       // 8
    public List<Vehicule> tarifSuperieur(@RequestParam BigDecimal tarif) {
        return vehiculeService.rechercherTarifSuperieurA(tarif);
    }

    @GetMapping("/vehicules/tarif-inferieur")                       // 9
    public List<Vehicule> tarifInferieur(@RequestParam BigDecimal tarif) {
        return vehiculeService.rechercherTarifInferieurA(tarif);
    }

    @GetMapping("/vehicules/tarif-superieur-egal")                  // 10
    public List<Vehicule> tarifSuperieurEgal(@RequestParam BigDecimal tarif) {
        return vehiculeService.rechercherTarifSuperieurOuEgalA(tarif);
    }

    @GetMapping("/vehicules/marque-statut")                         // 11
    public List<Vehicule> marqueEtStatut(@RequestParam String marque,
                                         @RequestParam StatutVehicule statut) {
        return vehiculeService.rechercherParMarqueEtStatut(marque, statut);
    }

    @GetMapping("/vehicules/suv-ou-berline")                        // 12
    public List<Vehicule> suvOuBerline() {
        return vehiculeService.rechercherParDeuxCategories(CategorieVehicule.SUV, CategorieVehicule.BERLINE);
    }

    @GetMapping("/vehicules/marque-tarif-inferieur")                // 13
    public List<Vehicule> marqueEtTarifInferieur(@RequestParam String marque,
                                                 @RequestParam BigDecimal tarif) {
        return vehiculeService.rechercherParMarqueEtTarifInferieurA(marque, tarif);
    }

    @GetMapping("/vehicules/disponibles/tarif-croissant")           // 17
    public List<Vehicule> disponiblesTarifCroissant() {
        return vehiculeService.afficherDisponiblesTarifCroissant();
    }

    @GetMapping("/vehicules/tarif-decroissant")                     // 18
    public List<Vehicule> tousTarifDecroissant() {
        return vehiculeService.afficherTousTarifDecroissant();
    }
}