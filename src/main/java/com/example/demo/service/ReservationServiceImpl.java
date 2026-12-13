package com.example.demo.service;

import com.example.demo.dto.ReservationResponseDto;
import com.example.demo.entities.*;
import com.example.demo.mapper.ReservationMapper;
import com.example.demo.repositories.*;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.*;

@Service
@AllArgsConstructor
public class ReservationServiceImpl implements IReservationService {

    ReservationRepository reservationRepository;
    BlocRepository blocRepository;
    EtudiantRepository etudiantRepository;
    ChambreRepository chambreRepository;
    ReservationMapper reservationMapper;

    @Override
    public List<Reservation> retrieveAllReservations() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation retrieveReservation(String idReservation) {
        return reservationRepository.findById(idReservation).orElse(null);
    }

    @Override
    public Reservation addReservation(Reservation r) {
        return reservationRepository.save(r);
    }

    @Override
    public void removeReservation(String idReservation) {
        reservationRepository.deleteById(idReservation);
    }

    @Override
    public Reservation modifyReservation(Reservation r) {
        return reservationRepository.save(r);
    }

    @Override
    @Transactional
    public Reservation ajouterReservation(long idBloc, long cinEtudiant) {
        // 1. Fetch bloc and student
        Bloc bloc = blocRepository.findById(idBloc).orElse(null);
        Etudiant etudiant = etudiantRepository.findByCin(cinEtudiant);

        if (bloc == null || etudiant == null) {
            return null;
        }

        // 2. Find a room in the bloc that hasn't reached its maximum capacity
        Chambre chambreDisponible = null;
        for (Chambre ch : bloc.getChambres()) {
            int maxCapacite = 0;
            if (ch.getTypeC() == TypeChambre.SIMPLE) maxCapacite = 1;
            else if (ch.getTypeC() == TypeChambre.DOUBLE) maxCapacite = 2;
            else if (ch.getTypeC() == TypeChambre.TRIPLE) maxCapacite = 3;

            int nbReservationsValides = 0;
            if (ch.getReservations() != null) {
                for (Reservation r : ch.getReservations()) {
                    if (Boolean.TRUE.equals(r.getEstValide())) {
                        nbReservationsValides++;
                    }
                }
            }

            if (nbReservationsValides < maxCapacite) {
                chambreDisponible = ch;
                break;
            }
        }

        if (chambreDisponible == null) {
            return null; // All rooms in this block are fully booked
        }

        // 3. Create Reservation
        int currentYear = LocalDate.now().getYear();
        String idRes = chambreDisponible.getNumeroChambre() + "-" + bloc.getNomBloc() + "-" + currentYear;

        Reservation reservation = new Reservation();
        reservation.setIdReservation(idRes);
        reservation.setAnneeUniversitaire(new Date());
        reservation.setEstValide(true);

        Set<Etudiant> etudiants = new HashSet<>();
        etudiants.add(etudiant);
        reservation.setEtudiants(etudiants);

        // Save reservation
        reservation = reservationRepository.save(reservation);

        // 4. Associate to room
        if (chambreDisponible.getReservations() == null) {
            chambreDisponible.setReservations(new HashSet<>());
        }
        chambreDisponible.getReservations().add(reservation);
        chambreRepository.save(chambreDisponible);

        return reservation;
    }

    @Override
    @Transactional
    public Reservation annulerReservation(long cinEtudiant) {
        Reservation reservation = reservationRepository.findActiveReservationByEtudiantCin(cinEtudiant);
        if (reservation == null) {
            return null;
        }

        // 1. Invalidate reservation
        reservation.setEstValide(false);

        // 2. Disassociate student
        if (reservation.getEtudiants() != null) {
            reservation.getEtudiants().clear();
        }

        // 3. Disassociate from chamber
        Chambre chambre = chambreRepository.findByReservationId(reservation.getIdReservation());
        if (chambre != null && chambre.getReservations() != null) {
            chambre.getReservations().remove(reservation);
            chambreRepository.save(chambre);
        }

        return reservationRepository.save(reservation);
    }

    @Override
    public List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(Date anneeUniversite, String nomUniversite) {
        return reservationRepository.findReservationsByAnneeUniversitaireEtNomUniversite(anneeUniversite, nomUniversite);
    }

    @Override
    public List<ReservationResponseDto> retrieveAllReservationsDto() {
        List<Reservation> reservations = reservationRepository.findAll();
        List<ReservationResponseDto> dtos = new ArrayList<>();

        for (Reservation res : reservations) {
            Chambre ch = chambreRepository.findByReservationId(res.getIdReservation());
            dtos.add(reservationMapper.toResponseDto(res, ch));
        }

        return dtos;
    }

    @Override
    public List<ReservationResponseDto> getReservationsByEtudiantCin(Long cinEtudiant) {
        List<Reservation> reservations = reservationRepository.findByEtudiantCin(cinEtudiant);
        List<ReservationResponseDto> dtos = new ArrayList<>();

        for (Reservation res : reservations) {
            Chambre ch = chambreRepository.findByReservationId(res.getIdReservation());
            dtos.add(reservationMapper.toResponseDto(res, ch));
        }

        return dtos;
    }
}