
package tn.esprit.autoloc.web.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.service.IMaintenance;

import java.util.List;

@RestController
@RequestMapping("/api/Maintenance")
@RequiredArgsConstructor
public class MaintenanceController {

    private final IMaintenance iMaintenance;

    @PostMapping("/addMaintenance")
    public Maintenance addMaintenance(
            @RequestBody Maintenance maintenance) {
        return iMaintenance.ajouterMaintenance(maintenance);
    }

    @GetMapping("/GetALL")
    public List<Maintenance> getAllMaintenances() {
        return iMaintenance.recupererMaintenances();
    }

    @GetMapping("/GetMaintenance/{idMaintenance}")
    public Maintenance getMaintenance(
            @PathVariable("idMaintenance") Long id) {
        return iMaintenance.recupererMaintenanceById(id);
    }

    @PutMapping("/updateMaintenance")
    public Maintenance updateMaintenance(
            @RequestBody Maintenance maintenance) {
        return iMaintenance.modifierMaintenance(maintenance);
    }

    @DeleteMapping("/DeleteMaintenance/{idMaintenance}")
    public void deleteMaintenance(
            @PathVariable("idMaintenance") Long id) {
        iMaintenance.supprimerMaintenance(id);
    }
}
