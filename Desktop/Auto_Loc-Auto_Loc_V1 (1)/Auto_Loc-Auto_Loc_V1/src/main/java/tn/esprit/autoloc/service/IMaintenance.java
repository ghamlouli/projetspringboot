
package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Maintenance;
import java.util.List;

public interface IMaintenance {

    Maintenance ajouterMaintenance(Maintenance maintenance);

    List<Maintenance> recupererMaintenances();

    Maintenance recupererMaintenanceById(Long idMaintenance);

    Maintenance modifierMaintenance(Maintenance maintenance);

    void supprimerMaintenance(Long idMaintenance);
}
