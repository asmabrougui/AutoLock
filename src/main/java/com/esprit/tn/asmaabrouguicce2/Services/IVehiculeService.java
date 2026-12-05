package com.esprit.tn.asmaabrouguicce2.Services;

import com.esprit.tn.asmaabrouguicce2.Domain.CategorieVehicule;
import com.esprit.tn.asmaabrouguicce2.Domain.StatutVehicule;
import com.esprit.tn.asmaabrouguicce2.Domain.Vehicule;
import com.esprit.tn.asmaabrouguicce2.web.dto.VehiculeDto;
import com.esprit.tn.asmaabrouguicce2.web.dto.VehiculeRequestDTO;
import com.esprit.tn.asmaabrouguicce2.web.dto.VehiculeResponseDTO;
import com.esprit.tn.asmaabrouguicce2.web.dto.VehiculeResumeDTO;
import org.yaml.snakeyaml.events.Event;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
    Vehicule addVehicule(Vehicule vehicule);
    Vehicule updateVehicule(Vehicule vehicule);
    Vehicule getVehicule(Long id);
    void deleteVehicule(Long id);
    List<Vehicule> getAllVehicules();
    Vehicule assignToAgence(Long idVehicule,Long idAgence);
    Vehicule assignToEquipements(Long idVehicule,Long idEquipement);
    Vehicule unassignFromAgence(Long idVehicule);
    Vehicule unassignEquipement(Long idVehicule, Long idEquipement);
    Vehicule addVehiculeAndAssignToAgence(Vehicule vehicule, Long agenceId);
    //VehiculeDto toDto(Vehicule vehicule);
    //VehiculeDto getVehiculeDto(Long id);
    List<Vehicule> afficherVehiculesParCategorie(CategorieVehicule categorie);
    List<Vehicule> afficherVehiculesParCategorieEtTarif(CategorieVehicule categorie,
                                                        BigDecimal min,
                                                        BigDecimal max);
    VehiculeResponseDTO findById(Long id);
    List<VehiculeResumeDTO> findAll();    VehiculeResponseDTO create (VehiculeRequestDTO dto);
    List<VehiculeResumeDTO> findByMarque(String marque);

    List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);
    List<VehiculeResumeDTO> findByTarifEntre(BigDecimal min, BigDecimal max);
    List<VehiculeResumeDTO> findByModeleContenant(String motCle);
    List<VehiculeResumeDTO> findByCategories(List<CategorieVehicule> categories);
    long countByStatut(StatutVehicule statut);
    List<VehiculeResumeDTO> findTop3MoinsChers();
    List<VehiculeResumeDTO> findByAgence(Long agenceId);
    List<VehiculeResumeDTO> findSansAgence();

    void alert();
    }
