
package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Equipement;
import java.util.List;

public interface IEquipement {

    Equipement ajouterEquipement(Equipement equipement);

    List<Equipement> recupererEquipements();

    Equipement recupererEquipementById(Long idEquipement);

    Equipement modifierEquipement(Equipement equipement);

    void supprimerEquipement(Long idEquipement);
}
