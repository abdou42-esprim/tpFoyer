package com.example.demo.repositories;

import com.example.demo.entities.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, String> {

    // Find active reservation for a student CIN
    @Query("SELECT r FROM Reservation r JOIN r.etudiants e WHERE e.cin = :cin AND r.estValide = true")
    Reservation findActiveReservationByEtudiantCin(@Param("cin") Long cin);

    // 3rd Service JPQL: Reservations by academic year and university name
    @Query("SELECT r FROM Universite u " +
            "JOIN u.foyer f " +
            "JOIN f.blocs b " +
            "JOIN b.chambres c " +
            "JOIN c.reservations r " +
            "WHERE u.nomUniversite = :nomUniv " +
            "AND FUNCTION('YEAR', r.anneeUniversitaire) = FUNCTION('YEAR', :anneeUniv)")
    List<Reservation> findReservationsByAnneeUniversitaireEtNomUniversite(
            @Param("anneeUniv") Date anneeUniversite,
            @Param("nomUniv") String nomUniversite
    );

    @Query("SELECT r FROM Reservation r JOIN r.etudiants e WHERE e.cin = :cin")
    List<Reservation> findByEtudiantCin(@Param("cin") Long cin);
}