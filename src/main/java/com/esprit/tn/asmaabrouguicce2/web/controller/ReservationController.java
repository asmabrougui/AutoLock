package com.esprit.tn.asmaabrouguicce2.web.controller;

import com.esprit.tn.asmaabrouguicce2.Domain.Reservation;
import com.esprit.tn.asmaabrouguicce2.Domain.Vehicule;
import com.esprit.tn.asmaabrouguicce2.Services.IReservationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Tag(name = "ReservationAsma", description = "Gestion des réservations")
@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final IReservationService iReservationService;

    @Operation(summary = "Afficher les réservations avant une date")
    @GetMapping("/avant-date")
    public List<Reservation> afficherReservationParDate(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return iReservationService.afficherReservationParDate(date);
    }

    @Operation(summary = "Lister les véhicules réservés par un client (email)")
    @GetMapping("/vehicules-client")
    public List<Vehicule> afficherVehiculesParEmailClient(@RequestParam String email) {
        return iReservationService.afficherVehiculesParEmailClient(email);
    }
}