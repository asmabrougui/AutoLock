package com.esprit.tn.asmaabrouguicce2.Services;

import com.esprit.tn.asmaabrouguicce2.Domain.Reservation;
import com.esprit.tn.asmaabrouguicce2.Domain.Vehicule;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {
    List<Reservation> afficherReservationParDate(LocalDate date);
    List<Vehicule> afficherVehiculesParEmailClient(String email);
}