
package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Paiement;
import java.util.List;

public interface IPaiement {

    Paiement ajouterPaiement(Paiement paiement);

    List<Paiement> recupererPaiements();

    Paiement recupererPaiementById(Long idPaiement);

    Paiement modifierPaiement(Paiement paiement);

    void supprimerPaiement(Long idPaiement);
}
