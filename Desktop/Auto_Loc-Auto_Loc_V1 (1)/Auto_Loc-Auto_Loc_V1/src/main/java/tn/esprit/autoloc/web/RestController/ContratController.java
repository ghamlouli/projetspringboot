
package tn.esprit.autoloc.web.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.service.IContrat;

import java.util.List;

@RestController
@RequestMapping("/api/Contrat")
@RequiredArgsConstructor
public class ContratController {

    private final IContrat iContrat;

    @PostMapping("/addContrat")
    public Contrat addContrat(@RequestBody Contrat contrat) {
        return iContrat.ajouterContrat(contrat);
    }

    @GetMapping("/GetALL")
    public List<Contrat> getAllContrats() {
        return iContrat.recupererContrats();
    }

    @GetMapping("/GetContrat/{idContrat}")
    public Contrat getContrat(@PathVariable("idContrat") Long id) {
        return iContrat.recupererContratById(id);
    }

    @PutMapping("/updateContrat")
    public Contrat updateContrat(@RequestBody Contrat contrat) {
        return iContrat.modifierContrat(contrat);
    }

    @DeleteMapping("/DeleteContrat/{idContrat}")
    public void deleteContrat(@PathVariable("idContrat") Long id) {
        iContrat.supprimerContrat(id);
    }
}
