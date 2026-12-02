package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.web.dto.VehiculeResponseDto;

import java.math.BigDecimal;
import java.util.List;

public interface IVehicule {

    Vehicule ajouterVehicule(Vehicule vehicule);

    List<Vehicule> recupererVehicules();

    Vehicule recupererVehiculeById(Long idVehicule);

    Vehicule modifierVehicule(Vehicule vehicule);

    void supprimerVehicule(Long idVehicule);

    Vehicule affecterVehicule(Long idVehicule, Long idAgence);

    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);

    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
    List<VehiculeResponseDto> recupererVehiculesParMarque(String marque);
    List<VehiculeResponseDto> recupererVehiculesMarqueContient(String marque);
    List<VehiculeResponseDto> recupererVehiculesTarifSuperieur(BigDecimal tarif);
    List<VehiculeResponseDto> recupererVehiculesParMarqueEtStatut(String marque, StatutVehicule statut);
    List<VehiculeResponseDto> recupererVehiculesParStatutTriesParTarifAsc(StatutVehicule statut);
}