package tn.esprit.autoloc.web.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.service.IEmploye;

import java.util.List;

@RestController
@RequestMapping("/api/Employe")
@RequiredArgsConstructor
public class EmployeController {

    private final IEmploye iEmploye;

    @PostMapping("/addEmploye")
    public Employe addEmploye(@RequestBody Employe employe) {
        return iEmploye.ajouterEmploye(employe);
    }

    @GetMapping("/GetALL")
    public List<Employe> getAllEmployes() {
        return iEmploye.recupererEmployes();
    }

    @GetMapping("/GetEmploye/{idEmploye}")
    public Employe getEmploye(@PathVariable("idEmploye") Long id) {
        return iEmploye.recupererEmployeById(id);
    }

    @PutMapping("/updateEmploye")
    public Employe updateEmploye(@RequestBody Employe employe) {
        return iEmploye.modifierEmploye(employe);
    }

    @DeleteMapping("/DeleteEmploye/{idEmploye}")
    public void deleteEmploye(@PathVariable("idEmploye") Long id) {
        iEmploye.supprimerEmploye(id);
    }

    @PutMapping("/desaffecterEmploye/{idEmploye}")
    public Employe desaffecterEmploye(@PathVariable("idEmploye") Long idEmploye) {
        return iEmploye.desaffecterEmploye(idEmploye);
    }

    @PutMapping("/affecterEmploye/{idEmploye}/{idAgence}")
    public Employe affecterEmploye(@PathVariable("idEmploye") Long idEmploye,
                                   @PathVariable("idAgence") Long idAgence) {
        return iEmploye.affecterEmploye(idEmploye, idAgence);
    }
}