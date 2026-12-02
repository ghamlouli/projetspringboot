package tn.esprit.autoloc.web.dto;

import lombok.*;
import tn.esprit.autoloc.domain.StatutReservation;
import java.time.LocalDate;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class ReservationResponseDto {
    private Long idReservation;
    private String dateDebut;
    private String dateFin;
    private StatutReservation statut;
    private String nomClient;
    private String prenomClient;
    private String marque;
    private String modele;
    private String immatriculation;
}