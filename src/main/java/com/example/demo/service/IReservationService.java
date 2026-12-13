package com.example.demo.service;

import com.example.demo.dto.ReservationResponseDto;
import com.example.demo.entities.Reservation;
import java.util.Date;
import java.util.List;

public interface IReservationService {
    // CRUD methods
    List<Reservation> retrieveAllReservations();
    Reservation retrieveReservation(String idReservation);
    Reservation addReservation(Reservation r);
    void removeReservation(String idReservation);
    Reservation modifyReservation(Reservation r);

    // Advanced Services
    Reservation ajouterReservation(long idBloc, long cinEtudiant);
    Reservation annulerReservation(long cinEtudiant);
    List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(Date anneeUniversite, String nomUniversite);
    List<ReservationResponseDto> retrieveAllReservationsDto();
    List<ReservationResponseDto> getReservationsByEtudiantCin(Long cinEtudiant);
}