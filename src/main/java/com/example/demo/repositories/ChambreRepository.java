package com.example.demo.repositories;

import com.example.demo.entities.Chambre;
import com.example.demo.entities.TypeChambre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChambreRepository extends JpaRepository<Chambre, Long> {

    // Find the chamber that holds a given reservation
    @Query("SELECT c FROM Chambre c JOIN c.reservations r WHERE r.idReservation = :idRes")
    Chambre findByReservationId(@Param("idRes") String idReservation);

    // 4th Service JPQL: Rooms belonging to the university's foyer with matching type and no active reservations this year
    @Query("SELECT c FROM Universite u " +
            "JOIN u.foyer f " +
            "JOIN f.blocs b " +
            "JOIN b.chambres c " +
            "WHERE u.nomUniversite = :nomUniv " +
            "AND c.typeC = :type " +
            "AND c.idChambre NOT IN (" +
            "   SELECT c2.idChambre FROM Chambre c2 JOIN c2.reservations r " +
            "   WHERE FUNCTION('YEAR', r.anneeUniversitaire) = FUNCTION('YEAR', CURRENT_DATE) " +
            "   AND r.estValide = true" +
            ")")
    List<Chambre> findChambresNonReserveesParNomUniversiteEtType(
            @Param("nomUniv") String nomUniversite,
            @Param("type") TypeChambre type
    );
}