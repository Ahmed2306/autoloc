package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.Reservation;
import java.time.LocalDate;
import java.util.List;

public interface IReservationService {
    Reservation ajouterReservation(Reservation reservation);
    Reservation modifierReservation(Reservation reservation);
    Reservation afficherReservationById(Long id);
    List<Reservation> afficherAllReservation();
    void supprimerReservation(Long id);

    List<Reservation> rechercherDebutApres(LocalDate date);
    List<Reservation> rechercherFinAvant(LocalDate date);
}
