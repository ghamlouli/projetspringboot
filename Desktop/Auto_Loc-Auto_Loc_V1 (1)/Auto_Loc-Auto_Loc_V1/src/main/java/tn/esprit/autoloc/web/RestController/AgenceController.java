
package tn.esprit.autoloc.web.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.service.IAgence;

import java.util.List;

@RestController
@RequestMapping("/api/Agence")
@RequiredArgsConstructor
@Tag(name="gestion agence")

public class AgenceController {

    private final IAgence iAgence;
    @Operation(description = "ajouter agence dans la base de donnee ")
    @PostMapping("/addAgence")
    public Agence addAgence(@RequestBody Agence agence) {
        return iAgence.ajouterAgence(agence);
    }

    @GetMapping("/GetALL")
    public List<Agence> getAllAgence() {
        return iAgence.recupererAgences();
    }

    @GetMapping("/GetAgence/{idAgence}")
    public Agence getAgence(@PathVariable("idAgence") Long id) {
        return iAgence.recupererAgenceById(id);
    }

    @PutMapping("/updateAgence")
    public Agence updateAgence(@RequestBody Agence agence) {
        return iAgence.modifierAgence(agence);
    }

    @DeleteMapping("/DeleteAgence/{idAgence}")
    public void deleteAgence(@PathVariable("idAgence") Long id) {
        iAgence.supprimerAgence(id);
    }
}
