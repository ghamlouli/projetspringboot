
package tn.esprit.autoloc.web.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.service.IEquipement;

import java.util.List;

@RestController
@RequestMapping("/api/Equipement")
@RequiredArgsConstructor
public class EquipementController {

    private final IEquipement iEquipement;

    @PostMapping("/addEquipement")
    public Equipement addEquipement(@RequestBody Equipement equipement) {
        return iEquipement.ajouterEquipement(equipement);
    }

    @GetMapping("/GetALL")
    public List<Equipement> getAllEquipements() {
        return iEquipement.recupererEquipements();
    }

    @GetMapping("/GetEquipement/{idEquipement}")
    public Equipement getEquipement(
            @PathVariable("idEquipement") Long id) {
        return iEquipement.recupererEquipementById(id);
    }

    @PutMapping("/updateEquipement")
    public Equipement updateEquipement(
            @RequestBody Equipement equipement) {
        return iEquipement.modifierEquipement(equipement);
    }

    @DeleteMapping("/DeleteEquipement/{idEquipement}")
    public void deleteEquipement(
            @PathVariable("idEquipement") Long id) {
        iEquipement.supprimerEquipement(id);
    }
}
