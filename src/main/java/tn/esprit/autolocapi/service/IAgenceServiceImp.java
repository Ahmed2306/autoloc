package tn.esprit.autolocapi.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolocapi.domain.Agence;
import tn.esprit.autolocapi.repository.AgenceRepository;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autolocapi.domain.CategorieVehicule;
import tn.esprit.autolocapi.domain.StatutVehicule;
import tn.esprit.autolocapi.domain.Vehicule;
import tn.esprit.autolocapi.repository.VehiculeRepository;
import java.math.BigDecimal;

import java.util.List;
@Service
@AllArgsConstructor
public class IAgenceServiceImp implements IAgenceService{
    private final AgenceRepository agenceRepository;
    private final VehiculeRepository vehiculeRepository;

    @Override
    public Agence ajouterAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence modifierAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence afficherAgenceById(Long id) {
        return agenceRepository.findById(id).orElse(null);
    }

    @Override
    public List<Agence> afficherAllAgence() {
        return agenceRepository.findAll();
    }

    @Override
    public void supprimerAgence(Long id) {
        agenceRepository.deleteById(id);
    }

    @Override
    @Transactional
    public Agence ajouterAgenceEtAffecterVehicules(Agence agence) {
        // 1. Enregistrer la nouvelle agence
        Agence agenceSauvegardee = agenceRepository.save(agence);

        // 2. Créer et enregistrer les deux nouveaux véhicules
        Vehicule v1 = new Vehicule();
        v1.setImmatriculation("201 TUN 1001");
        v1.setMarque("Peugeot");
        v1.setModele("208");
        v1.setCategorie(CategorieVehicule.CITADINE);
        v1.setTarifJournalier(new BigDecimal("80.00"));
        v1.setStatut(StatutVehicule.DISPONIBLE);

        Vehicule v2 = new Vehicule();
        v2.setImmatriculation("202 TUN 2002");
        v2.setMarque("Renault");
        v2.setModele("Clio");
        v2.setCategorie(CategorieVehicule.BERLINE);
        v2.setTarifJournalier(new BigDecimal("100.00"));
        v2.setStatut(StatutVehicule.DISPONIBLE);

        v1 = vehiculeRepository.save(v1);
        v2 = vehiculeRepository.save(v2);

        // 3. Affecter chaque véhicule à l'agence
        v1.setAgence(agenceSauvegardee);
        v2.setAgence(agenceSauvegardee);
        vehiculeRepository.save(v1);
        vehiculeRepository.save(v2);

        return agenceSauvegardee;
    }

}
