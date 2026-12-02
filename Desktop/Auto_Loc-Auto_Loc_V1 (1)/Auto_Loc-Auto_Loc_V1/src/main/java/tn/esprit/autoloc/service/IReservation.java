
package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.web.dto.ReservationResponseDto;

import java.util.List;

public interface IReservation {

    Reservation ajouterReservation(Reservation reservation);

    List<Reservation> recupererReservations();

    Reservation recupererReservationById(Long idReservation);

    Reservation modifierReservation(Reservation reservation);

    void supprimerReservation(Long idReservation);
    List<ReservationResponseDto> recupererReservationsDto();

    List<ReservationResponseDto> recupererReservationsParClient(Long idClient);
    List<ReservationResponseDto> recupererReservationsDebutApres(String date);
}
