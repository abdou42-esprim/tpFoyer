package com.example.demo.mapper;

import com.example.demo.dto.ReservationResponseDto;
import com.example.demo.entities.Chambre;
import com.example.demo.entities.Etudiant;
import com.example.demo.entities.Reservation;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Collections;
import java.util.List;
import java.util.Set;

@Mapper(componentModel = "spring")
public interface ReservationMapper {

    @Mapping(target = "idReservation", source = "reservation.idReservation")
    @Mapping(target = "anneeUniversitaire", source = "reservation.anneeUniversitaire")
    @Mapping(target = "estValide", source = "reservation.estValide")
    @Mapping(target = "numeroChambre", source = "chambre.numeroChambre")
    @Mapping(target = "typeChambre", source = "chambre.typeC")
    @Mapping(target = "nomBloc", source = "chambre.bloc.nomBloc")
    @Mapping(target = "etudiants", source = "reservation.etudiants")
    ReservationResponseDto toResponseDto(Reservation reservation, Chambre chambre);

    // Formats each Etudiant into "Nom Prénom"
    default List<String> mapEtudiants(Set<Etudiant> etudiants) {
        if (etudiants == null) {
            return Collections.emptyList();
        }
        return etudiants.stream()
                .map(e -> e.getNomEt() + " " + e.getPrenomEt())
                .toList();
    }
}
