package com.esprit.tn.asmaabrouguicce2.Repository;

import com.esprit.tn.asmaabrouguicce2.Domain.Agence;
import com.esprit.tn.asmaabrouguicce2.Domain.CategorieVehicule;
import com.esprit.tn.asmaabrouguicce2.Domain.StatutVehicule;
import com.esprit.tn.asmaabrouguicce2.Domain.Vehicule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import java.math.BigDecimal;
import java.util.List;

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


}
