package com.example.demo.dto;

import com.example.demo.entities.TypeChambre;
import java.util.Date;
import java.util.List;

public record ReservationResponseDto(
        String idReservation,
        Date anneeUniversitaire,
        boolean estValide,
        Long numeroChambre,
        TypeChambre typeChambre,
        String nomBloc,
        List<String> etudiants
) {}