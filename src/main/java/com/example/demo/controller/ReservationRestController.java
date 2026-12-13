package com.example.demo.controller;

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

    // CRUD endpoints
    @GetMapping("/retrieve-all-reservations")
    public List<Reservation> getReservations() {
        return reservationService.retrieveAllReservations();
    }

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
    // POST http://localhost:8081/tpfoyer/reservation/ajouter-reservation/1/12345678
    @PostMapping("/ajouter-reservation/{id-bloc}/{cin-etudiant}")
    public Reservation ajouterReservation(
            @PathVariable("id-bloc") long idBloc,
            @PathVariable("cin-etudiant") long cinEtudiant) {
        return reservationService.ajouterReservation(idBloc, cinEtudiant);
    }

    // 2nd Service Endpoint
    // PUT http://localhost:8081/tpfoyer/reservation/annuler-reservation/12345678
    @PutMapping("/annuler-reservation/{cin-etudiant}")
    public Reservation annulerReservation(@PathVariable("cin-etudiant") long cinEtudiant) {
        return reservationService.annulerReservation(cinEtudiant);
    }

    // 3rd Service Endpoint
    // GET http://localhost:8081/tpfoyer/reservation/get-by-annee-et-universite?anneeUniversite=2024-01-01&nomUniversite=ESPRIT
    @GetMapping("/get-by-annee-et-universite")
    public List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(
            @RequestParam("anneeUniversite") @DateTimeFormat(pattern = "yyyy-MM-dd") Date anneeUniversite,
            @RequestParam("nomUniversite") String nomUniversite) {
        return reservationService.getReservationParAnneeUniversitaireEtNomUniversite(anneeUniversite, nomUniversite);
    }
}