package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.Mapper.IVehiculeMapper;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IEquipementRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;
import tn.esprit.autoloc.web.dto.VehiculeResponseDto;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehicule {

    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;
    private final IVehiculeMapper vehiculeMapper;
    @Override
    public Vehicule ajouterVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public List<Vehicule> recupererVehicules() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule recupererVehiculeById(Long idVehicule) {
        return vehiculeRepository.findById(idVehicule).orElse(null);
    }

    @Override
    public Vehicule modifierVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public void supprimerVehicule(Long idVehicule) {
        vehiculeRepository.deleteById(idVehicule);
    }

    @Override
    @Transactional
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).get();
        Agence agence = agenceRepository.findById(idAgence).get();
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).get();
        Equipement equipement = equipementRepository.findById(idEquipement).get();
        if (vehicule.getEquipements() == null) {
            vehicule.setEquipements(new HashSet<>());
        }
        vehicule.getEquipements().add(equipement);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).get();
        Equipement equipement = equipementRepository.findById(idEquipement).get();
        vehicule.getEquipements().remove(equipement);
        return vehiculeRepository.save(vehicule);
    }
    @Override
    public List<VehiculeResponseDto> recupererVehiculesParMarque(String marque) {
        return vehiculeMapper.toDtoList(vehiculeRepository.findByMarque(marque));
    }

    @Override
    public List<VehiculeResponseDto> recupererVehiculesMarqueContient(String marque) {
        return vehiculeMapper.toDtoList(vehiculeRepository.findByMarqueContaining(marque));
    }

    @Override
    public List<VehiculeResponseDto> recupererVehiculesTarifSuperieur(BigDecimal tarif) {
        return vehiculeMapper.toDtoList(vehiculeRepository.findByTarifJournalierGreaterThan(tarif));
    }

    @Override
    public List<VehiculeResponseDto> recupererVehiculesParMarqueEtStatut(String marque, StatutVehicule statut) {
        return vehiculeMapper.toDtoList(vehiculeRepository.findByMarqueAndStatut(marque, statut));
    }

    @Override
    public List<VehiculeResponseDto> recupererVehiculesParStatutTriesParTarifAsc(StatutVehicule statut) {
        return vehiculeMapper.toDtoList(vehiculeRepository.findByStatutOrderByTarifJournalierAsc(statut));
    }
}