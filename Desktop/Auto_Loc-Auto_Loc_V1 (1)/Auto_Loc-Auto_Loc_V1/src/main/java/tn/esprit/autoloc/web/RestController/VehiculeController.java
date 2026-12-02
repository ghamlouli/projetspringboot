package tn.esprit.autoloc.web.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehicule;
import tn.esprit.autoloc.web.dto.VehiculeResponseDto;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/Vehicule")
@RequiredArgsConstructor
public class VehiculeController {

    private final IVehicule iVehicule;

    @PostMapping("/addVehicule")
    public Vehicule addVehicule(@RequestBody Vehicule vehicule) {
        return iVehicule.ajouterVehicule(vehicule);
    }

    @GetMapping("/GetALL")
    public List<Vehicule> getAllVehicules() {
        return iVehicule.recupererVehicules();
    }

    @GetMapping("/GetVehicule/{idVehicule}")
    public Vehicule getVehicule(
            @PathVariable("idVehicule") Long id) {
        return iVehicule.recupererVehiculeById(id);
    }

    @PutMapping("/updateVehicule")
    public Vehicule updateVehicule(@RequestBody Vehicule vehicule) {
        return iVehicule.modifierVehicule(vehicule);
    }

    @DeleteMapping("/DeleteVehicule/{idVehicule}")
    public void deleteVehicule(
            @PathVariable("idVehicule") Long id) {
        iVehicule.supprimerVehicule(id);
    }

    @PutMapping("/affecterVehicule/{idVehicule}/{idAgence}")
    public Vehicule affecterVehicule(@PathVariable("idVehicule") Long idVehicule,
                                     @PathVariable("idAgence") Long idAgence) {
        return iVehicule.affecterVehicule(idVehicule, idAgence);
    }

    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable("idVehicule") Long idVehicule,
                                       @PathVariable("idEquipement") Long idEquipement) {
        return iVehicule.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable("idVehicule") Long idVehicule,
                                          @PathVariable("idEquipement") Long idEquipement) {
        return iVehicule.desaffecterEquipement(idVehicule, idEquipement);
    }
    // n°1  : GET /api/Vehicule/marque/Peugeot
    @GetMapping("/marque/{marque}")
    public List<VehiculeResponseDto> getVehiculesByMarque(@PathVariable("marque") String marque) {
        return iVehicule.recupererVehiculesParMarque(marque);
    }

    // n°5  : GET /api/Vehicule/marque-contient/eu
    @GetMapping("/marque-contient/{texte}")
    public List<VehiculeResponseDto> getVehiculesMarqueContient(@PathVariable("texte") String texte) {
        return iVehicule.recupererVehiculesMarqueContient(texte);
    }

    // n°8  : GET /api/Vehicule/tarif-superieur/100
    @GetMapping("/tarif-superieur/{tarif}")
    public List<VehiculeResponseDto> getVehiculesTarifSuperieur(@PathVariable("tarif") BigDecimal tarif) {
        return iVehicule.recupererVehiculesTarifSuperieur(tarif);
    }

    // n°11 : GET /api/Vehicule/marque/Peugeot/disponibles
    @GetMapping("/marque/{marque}/disponibles")
    public List<VehiculeResponseDto> getVehiculesDisponiblesByMarque(@PathVariable("marque") String marque) {
        return iVehicule.recupererVehiculesParMarqueEtStatut(marque, StatutVehicule.DISPONIBLE);
    }

    // n°17 : GET /api/Vehicule/disponibles/tri-tarif-croissant
    @GetMapping("/disponibles/tri-tarif-croissant")
    public List<VehiculeResponseDto> getVehiculesDisponiblesTriesParTarif() {
        return iVehicule.recupererVehiculesParStatutTriesParTarifAsc(StatutVehicule.DISPONIBLE);
    }
}