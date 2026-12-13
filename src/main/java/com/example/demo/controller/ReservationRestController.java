package com.example.demo.controller;

import com.example.demo.dto.ReservationResponseDto;
import com.example.demo.entities.Reservation;
import com.example.demo.service.IReservationService;
import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/reservation")
public class ReservationRestController {

    IReservationService reservationService;

    // ==========================================
    // DTO Endpoints (Workshop Scénario 2)
    // ==========================================

    // GET http://localhost:8081/tpfoyer/reservation/retrieve-all-reservations
    @GetMapping("/retrieve-all-reservations")
    public List<ReservationResponseDto> retrieveAllReservations() {
        return reservationService.retrieveAllReservationsDto();
    }

    // GET http://localhost:8081/tpfoyer/reservation/reservations/etudiant/{cinEtudiant}
    @GetMapping("/reservations/etudiant/{cinEtudiant}")
    public List<ReservationResponseDto> getReservationsByEtudiantCin(@PathVariable("cinEtudiant") Long cinEtudiant) {
        return reservationService.getReservationsByEtudiantCin(cinEtudiant);
    }

    // ==========================================
    // Advanced & Other CRUD Endpoints
    // ==========================================

    @GetMapping("/retrieve-reservation/{reservation-id}")
    public Reservation retrieveReservation(@PathVariable("reservation-id") String resId) {
        return reservationService.retrieveReservation(resId);
    }

    @PostMapping("/add-reservation")
    public Reservation addReservation(@RequestBody Reservation r) {
        return reservationService.addReservation(r);
    }

    @DeleteMapping("/remove-reservation/{reservation-id}")
    public void removeReservation(@PathVariable("reservation-id") String resId) {
        reservationService.removeReservation(resId);
    }

    @PutMapping("/modify-reservation")
    public Reservation modifyReservation(@RequestBody Reservation r) {
        return reservationService.modifyReservation(r);
    }

    // 1st Service Endpoint
    @PostMapping("/ajouter-reservation/{id-bloc}/{cin-etudiant}")
    public Reservation ajouterReservation(
            @PathVariable("id-bloc") long idBloc,
            @PathVariable("cin-etudiant") long cinEtudiant) {
        return reservationService.ajouterReservation(idBloc, cinEtudiant);
    }

    // 2nd Service Endpoint
    @PutMapping("/annuler-reservation/{cin-etudiant}")
    public Reservation annulerReservation(@PathVariable("cin-etudiant") long cinEtudiant) {
        return reservationService.annulerReservation(cinEtudiant);
    }

    // 3rd Service Endpoint
    @GetMapping("/get-by-annee-et-universite")
    public List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(
            @RequestParam("anneeUniversite") @DateTimeFormat(pattern = "yyyy-MM-dd") Date anneeUniversite,
            @RequestParam("nomUniversite") String nomUniversite) {
        return reservationService.getReservationParAnneeUniversitaireEtNomUniversite(anneeUniversite, nomUniversite);
    }
}