package tn.esprit.autoloc.web.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.service.IReservation;
import tn.esprit.autoloc.web.dto.ReservationResponseDto;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ReservationController {

    private final IReservation iReservation;


    @GetMapping("/reservations")
    public List<ReservationResponseDto> getAllReservationsDto() {
        return iReservation.recupererReservationsDto();
    }


    @GetMapping("/reservations/client/{idClient}")
    public List<ReservationResponseDto> getReservationsByClient(
            @PathVariable("idClient") Long idClient) {
        return iReservation.recupererReservationsParClient(idClient);
    }


    @PostMapping("/Reservation/addReservation")
    public Reservation addReservation(@RequestBody Reservation reservation) {
        return iReservation.ajouterReservation(reservation);
    }

    @GetMapping("/Reservation/GetALL")
    public List<Reservation> getAllReservations() {
        return iReservation.recupererReservations();
    }

    @GetMapping("/Reservation/GetReservation/{idReservation}")
    public Reservation getReservation(@PathVariable("idReservation") Long id) {
        return iReservation.recupererReservationById(id);
    }

    @PutMapping("/Reservation/updateReservation")
    public Reservation updateReservation(@RequestBody Reservation reservation) {
        return iReservation.modifierReservation(reservation);
    }

    @DeleteMapping("/Reservation/DeleteReservation/{idReservation}")
    public void deleteReservation(@PathVariable("idReservation") Long id) {
        iReservation.supprimerReservation(id);
    }
    @GetMapping("/reservations/debut-apres")
    public List<ReservationResponseDto> getReservationsDebutApres(@RequestParam("date") String date) {
        return iReservation.recupererReservationsDebutApres(date);
    }
}