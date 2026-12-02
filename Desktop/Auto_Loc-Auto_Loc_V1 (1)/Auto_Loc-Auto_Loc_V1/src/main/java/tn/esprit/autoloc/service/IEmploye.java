package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Employe;
import java.util.List;

public interface IEmploye {

    Employe ajouterEmploye(Employe employe);

    List<Employe> recupererEmployes();

    Employe recupererEmployeById(Long idEmploye);

    Employe modifierEmploye(Employe employe);

    void supprimerEmploye(Long idEmploye);

    Employe desaffecterEmploye(Long idEmploye);

    Employe affecterEmploye(Long idEmploye, Long idAgence);
}