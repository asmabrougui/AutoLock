package com.esprit.tn.asmaabrouguicce2.Repository;

import com.esprit.tn.asmaabrouguicce2.Domain.Agence;
import com.esprit.tn.asmaabrouguicce2.Domain.CategorieVehicule;
import com.esprit.tn.asmaabrouguicce2.Domain.StatutVehicule;
import com.esprit.tn.asmaabrouguicce2.Domain.Vehicule;
import com.esprit.tn.asmaabrouguicce2.web.dto.NbVehiculesAgenceDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    List<Vehicule> findByCategorieVehicule(CategorieVehicule categorie);
    List<Vehicule> findByCategorieVehiculeAndTarifJournalierBetween(CategorieVehicule categorieVehicule,
                                                                    BigDecimal min,
                                                                    BigDecimal max);
    List<Vehicule> findByMarque(String marque);
    List<Vehicule> findByCategorieVehiculeAndStatut(CategorieVehicule categorie, StatutVehicule statut);
    List<Vehicule> findByTarifJournalierBetweenOrderByTarifJournalierAsc(BigDecimal min, BigDecimal max);
    List<Vehicule> findByModeleContainingIgnoreCase(String motCle);

    List<Vehicule> findByCategorieVehiculeIn(List<CategorieVehicule> categories);

    boolean existsByImmatriculation(String immatriculation);

    long countByStatut(StatutVehicule statut);

    List<Vehicule> findTop3ByOrderByTarifJournalierAsc();

    List<Vehicule> findByAgence_IdAgence(Long agenceId);

    List<Vehicule> findByAgenceIsNull();

    // J1 : véhicules des agences d'une ville
    @Query("SELECT v FROM Vehicule v JOIN v.agence a WHERE a.ville = :ville")
    List<Vehicule> findByVilleAgence(@Param("ville") String ville);

    // J2 : véhicules possédant un équipement donné
    @Query("SELECT DISTINCT v FROM Vehicule v JOIN v.equipements e WHERE e.libelle = :libelle")
    List<Vehicule> findByEquipement(@Param("libelle") String libelle);

    // J3 : véhicules possédant au moins N équipements
    @Query("""
       SELECT v FROM Vehicule v JOIN v.equipements e
       GROUP BY v
       HAVING COUNT(e) >= :n
       """)
    List<Vehicule> findAvecAuMoinsNEquipements(@Param("n") long n);

    // J4 : véhicules déjà réservés par un client
    @Query("""
       SELECT DISTINCT v FROM Reservation r
       JOIN r.vehicule v
       JOIN r.client c
       WHERE c.idClient = :clientId
       """)
    List<Vehicule> findReservesParClient(@Param("clientId") Long clientId);

    // J5 : véhicules jamais réservés
    @Query("""
       SELECT v FROM Vehicule v
       WHERE NOT EXISTS (SELECT r FROM Reservation r WHERE r.vehicule = v)
       """)
    List<Vehicule> findJamaisReserves();

    // J6 : véhicules en maintenance à une date
    @Query("""
       SELECT DISTINCT v FROM Vehicule v JOIN v.maintenances m
       WHERE :date BETWEEN m.dateDebut AND m.dateFin
       """)
    List<Vehicule> findEnMaintenanceLe(@Param("date") LocalDate date);

    // J7 : un véhicule avec son agence et ses équipements en une seule requête
    @Query("""
       SELECT v FROM Vehicule v
       LEFT JOIN FETCH v.agence
       LEFT JOIN FETCH v.equipements
       WHERE v.idVehicule = :id
       """)
    Optional<Vehicule> findByIdAvecEquipements(@Param("id") Long id);

    // J8 : nombre de véhicules par agence, directement en DTO
    @Query("""
       SELECT new com.esprit.tn.asmaabrouguicce2.web.dto.NbVehiculesAgenceDTO(a.nom, COUNT(v))
       FROM Agence a LEFT JOIN a.vehicules v
       GROUP BY a.idAgence, a.nom
       """)
    List<NbVehiculesAgenceDTO> compterParAgence();


}
