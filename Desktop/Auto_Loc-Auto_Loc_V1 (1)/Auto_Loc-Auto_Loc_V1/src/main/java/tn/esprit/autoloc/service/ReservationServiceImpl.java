
package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Mapper.IReservationMapper;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.repository.IReservationRepository;
import tn.esprit.autoloc.web.dto.ReservationResponseDto;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements IReservation {

    private final IReservationRepository reservationRepository;
    private final IReservationMapper reservationMapper;

    @Override
    public Reservation ajouterReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public List<Reservation> recupererReservations() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation recupererReservationById(Long idReservation) {
        return reservationRepository.findById(idReservation).orElse(null);
    }

    @Override
    public Reservation modifierReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public void supprimerReservation(Long idReservation) {
        reservationRepository.deleteById(idReservation);
    }@Override
    public List<ReservationResponseDto> recupererReservationsDto() {
        return reservationMapper.toDtoList(reservationRepository.findAll());
    }

    @Override
    public List<ReservationResponseDto> recupererReservationsParClient(Long idClient) {
        return reservationMapper.toDtoList(reservationRepository.findByClient_IdClient(idClient));
    }
    @Override
    public List<ReservationResponseDto> recupererReservationsDebutApres(String date) {
        return reservationMapper.toDtoList(
                reservationRepository.findByDateDebutAfter(LocalDate.parse(date)));
    }
}
