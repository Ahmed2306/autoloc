package tn.esprit.autolocapi.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocapi.domain.Agence;
import tn.esprit.autolocapi.service.IAgenceService;

import java.util.List;

@RestController
@AllArgsConstructor
public class AgenceController {
    private final IAgenceService agenceService;
    @GetMapping("/afficherToutesAgences")
    public List<Agence> getAllAgence(){
        return agenceService.afficherAllAgence();
    }
    @PostMapping("/ajouterAgence")
    public Agence ajouterAgence(@RequestBody Agence agence){
        return agenceService.ajouterAgence(agence);
    }
    @PutMapping("/modifieragence")
    public Agence modifierAgence(@RequestBody Agence agence){
        return agenceService.modifierAgence(agence);
    }
    @GetMapping("/afficherAgence/{id}")
    public Agence afficheAgence(@PathVariable Long id){
        return  agenceService.afficherAgenceById(id);
    }
    @DeleteMapping("/supprimerAgence/{id}")
    public void supprimerAgence(@PathVariable Long id){
        agenceService.supprimerAgence(id);
    }

    @PostMapping("/ajouterAgenceEtAffecterVehicules")
    public Agence ajouterAgenceEtAffecterVehicules(@RequestBody Agence agence){
        return agenceService.ajouterAgenceEtAffecterVehicules(agence);
    }

    @GetMapping("/agences/ville/{ville}")                           // 4
    public List<Agence> parVille(@PathVariable String ville) {
        return agenceService.rechercherParVille(ville);
    }

    @GetMapping("/agences/nom-se-termine")                          // 7
    public List<Agence> nomSeTermine(@RequestParam String suffixe) {
        return agenceService.rechercherNomSeTerminantPar(suffixe);
    }
}
