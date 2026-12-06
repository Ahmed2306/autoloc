package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.Maintenance;
import java.time.LocalDate;
import java.util.List;

public interface IMaintenanceService {
    Maintenance ajouterMaintenance(Maintenance maintenance);
    Maintenance modifierMaintenance(Maintenance maintenance);
    Maintenance afficherMaintenanceById(Long id);
    List<Maintenance> afficherAllMaintenance();
    void supprimerMaintenance(Long id);

    List<Maintenance> rechercherFinEntre(LocalDate debut, LocalDate fin);
}
