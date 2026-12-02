
package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Contrat;
import java.util.List;

public interface IContrat {

    Contrat ajouterContrat(Contrat contrat);

    List<Contrat> recupererContrats();

    Contrat recupererContratById(Long idContrat);

    Contrat modifierContrat(Contrat contrat);

    void supprimerContrat(Long idContrat);
}
