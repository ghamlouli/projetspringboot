
package tn.esprit.autoloc.web.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.service.IPaiement;

import java.util.List;

@RestController
@RequestMapping("/api/Paiement")
@RequiredArgsConstructor
public class PaiementController {

    private final IPaiement iPaiement;

    @PostMapping("/addPaiement")
    public Paiement addPaiement(@RequestBody Paiement paiement) {
        return iPaiement.ajouterPaiement(paiement);
    }

    @GetMapping("/GetALL")
    public List<Paiement> getAllPaiements() {
        return iPaiement.recupererPaiements();
    }

    @GetMapping("/GetPaiement/{idPaiement}")
    public Paiement getPaiement(
            @PathVariable("idPaiement") Long id) {
        return iPaiement.recupererPaiementById(id);
    }

    @PutMapping("/updatePaiement")
    public Paiement updatePaiement(
            @RequestBody Paiement paiement) {
        return iPaiement.modifierPaiement(paiement);
    }

    @DeleteMapping("/DeletePaiement/{idPaiement}")
    public void deletePaiement(
            @PathVariable("idPaiement") Long id) {
        iPaiement.supprimerPaiement(id);
    }
}
