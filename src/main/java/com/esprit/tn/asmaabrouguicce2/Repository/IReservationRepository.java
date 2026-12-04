package com.esprit.tn.asmaabrouguicce2.Repository;

import com.esprit.tn.asmaabrouguicce2.Domain.Reservation;
import com.esprit.tn.asmaabrouguicce2.Domain.Vehicule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByClient_Email(String email);

    @Query("SELECT res FROM Reservation res WHERE res.dateDebut < :d")
    List<Reservation> afficherReservationParDate(@Param("d") LocalDate d);

    @Query("SELECT v FROM Reservation res JOIN res.vehicule v JOIN res.client c WHERE c.email = :e")
    List<Vehicule> afficherVehiculesParEmailClient(@Param("e") String e);
}