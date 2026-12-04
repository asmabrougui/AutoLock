package com.esprit.tn.asmaabrouguicce2.Services.Imps;

import com.esprit.tn.asmaabrouguicce2.Domain.Reservation;
import com.esprit.tn.asmaabrouguicce2.Domain.Vehicule;
import com.esprit.tn.asmaabrouguicce2.Repository.IReservationRepository;
import com.esprit.tn.asmaabrouguicce2.Services.IReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationServices implements IReservationService {

    private final IReservationRepository iReservationRepository;

    @Override
    public List<Reservation> afficherReservationParDate(LocalDate date) {
        return iReservationRepository.afficherReservationParDate(date);
    }

    @Override
    public List<Vehicule> afficherVehiculesParEmailClient(String email) {
        return iReservationRepository.afficherVehiculesParEmailClient(email);
    }
}