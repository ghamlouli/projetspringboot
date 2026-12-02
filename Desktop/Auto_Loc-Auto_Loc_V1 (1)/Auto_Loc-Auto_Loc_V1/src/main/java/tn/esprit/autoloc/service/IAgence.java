
package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Agence;
import java.util.List;

public interface IAgence {

    Agence ajouterAgence(Agence agence);

    List<Agence> recupererAgences();

    Agence recupererAgenceById(Long idAgence);

    Agence modifierAgence(Agence agence);

    void supprimerAgence(Long idAgence);
}
