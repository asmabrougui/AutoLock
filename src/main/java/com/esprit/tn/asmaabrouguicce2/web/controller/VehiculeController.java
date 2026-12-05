package com.esprit.tn.asmaabrouguicce2.web.controller;

import com.esprit.tn.asmaabrouguicce2.Domain.CategorieVehicule;
import com.esprit.tn.asmaabrouguicce2.Domain.StatutVehicule;
import com.esprit.tn.asmaabrouguicce2.Domain.Vehicule;
import com.esprit.tn.asmaabrouguicce2.Services.IVehiculeService;
import com.esprit.tn.asmaabrouguicce2.web.dto.VehiculeRequestDTO;
import com.esprit.tn.asmaabrouguicce2.web.dto.VehiculeResponseDTO;
import com.esprit.tn.asmaabrouguicce2.web.dto.VehiculeResumeDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.math.BigDecimal;
import java.util.List;

@Tag(name = "VehiculeAsma", description = "Gestion Vehicules")
@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
public class VehiculeController {
    private final IVehiculeService iVehiculeService;

    // ANCIEN : remplacé par create(VehiculeRequestDTO)
    //@Operation(summary = "Ajouter Vehicules")
    //@PostMapping
    //Vehicule createVehicule(@RequestBody Vehicule vehicule) {
    //    return iVehiculeService.addVehicule(vehicule);
    //}

    // ANCIEN : remplacé par findById(Long)
    //@GetMapping("/{id}")
    //Vehicule getVehicule(@PathVariable Long id) {
    //    return iVehiculeService.getVehicule(id);
    //}

    @PutMapping("{id}")
    Vehicule modifyVehicule(@PathVariable Long id, @RequestBody Vehicule vehicule) {
        return iVehiculeService.updateVehicule(vehicule);
    }

    @DeleteMapping("{id}")
    void deleteVehicule(@PathVariable Long id) {
        iVehiculeService.deleteVehicule(id);
    }

    // ANCIEN : remplacé par findAll()
    //@GetMapping
    //List<Vehicule> getAllVehicules() {
    //    return iVehiculeService.getAllVehicules();
    //}

    @PutMapping("/assign/{idVehicule}/{idAgence}")
    Vehicule assignToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return iVehiculeService.assignToAgence(idVehicule, idAgence);
    }

    @PutMapping("/assign-equipement/{idVehicule}/{idEquipement}")
    Vehicule assignToEquipements(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return iVehiculeService.assignToEquipements(idVehicule, idEquipement);
    }

    @PutMapping("/unassign/{idVehicule}")
    Vehicule unassignFromAgence(@PathVariable Long idVehicule) {
        return iVehiculeService.unassignFromAgence(idVehicule);
    }

    @PutMapping("/unassign-equipement/{idVehicule}/{idEquipement}")
    Vehicule unassignEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return iVehiculeService.unassignEquipement(idVehicule, idEquipement);
    }

    @PostMapping("/agence/{agenceId}")
    public ResponseEntity<Vehicule> addVehiculeAndAssignToAgence(@PathVariable Long agenceId,
                                                                 @RequestBody Vehicule vehicule) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(iVehiculeService.addVehiculeAndAssignToAgence(vehicule, agenceId));
    }

    // ANCIEN : DTO remplacé par VehiculeResponseDTO
    //@GetMapping("/dto/{idVehicule}")
    //public VehiculeDto getVehiculeDto(@PathVariable Long idVehicule) {
    //    return iVehiculeService.getVehiculeDto(idVehicule);
    //}

    @GetMapping("/listerVehiculeCategorie/{categorie}")
    List<Vehicule> listerVehiculeCategorie(@PathVariable CategorieVehicule categorie) {
        return iVehiculeService.afficherVehiculesParCategorie(categorie);
    }

    @GetMapping("/listerVehiculeCategorieTarif/{categorie}")
    List<Vehicule> listerVehiculeCategorieTarif(@PathVariable CategorieVehicule categorie,
                                                @RequestParam BigDecimal min,
                                                @RequestParam BigDecimal max) {
        return iVehiculeService.afficherVehiculesParCategorieEtTarif(categorie, min, max);
    }

    // NOUVEAUX endpoints avec DTO
    @Operation(summary = "Lister les véhicules (résumé)")
    @GetMapping
    public List<VehiculeResumeDTO> findAll() {
        return iVehiculeService.findAll();
    }

    @Operation(summary = "Afficher un véhicule (détail)")
    @GetMapping("/{id}")
    public VehiculeResponseDTO findById(@PathVariable Long id) {
        return iVehiculeService.findById(id);
    }

    @Operation(summary = "Ajouter un véhicule")
    @PostMapping
    public ResponseEntity<VehiculeResponseDTO> create(@Valid @RequestBody VehiculeRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(iVehiculeService.create(dto));
    }

    @GetMapping("/recherche/marque/{marque}")
    public List<VehiculeResumeDTO> findByMarque(@PathVariable String marque) {
        return iVehiculeService.findByMarque(marque);
    }
    @GetMapping("/recherche/categorie/{categorie}/statut/{statut}")
    public List<VehiculeResumeDTO> findByCategorieAndStatut(@PathVariable CategorieVehicule categorie,
                                                            @PathVariable StatutVehicule statut) {
        return iVehiculeService.findByCategorieAndStatut(categorie, statut);
    }

    @GetMapping("/recherche/tarif/{min}/{max}")
    public List<VehiculeResumeDTO> findByTarifEntre(@PathVariable BigDecimal min,
                                                    @PathVariable BigDecimal max) {
        return iVehiculeService.findByTarifEntre(min, max);
    }

    @GetMapping("/recherche/modele/{motCle}")
    public List<VehiculeResumeDTO> findByModeleContenant(@PathVariable String motCle) {
        return iVehiculeService.findByModeleContenant(motCle);
    }

    @GetMapping("/recherche/categories/{categories}")
    public List<VehiculeResumeDTO> findByCategories(@PathVariable List<CategorieVehicule> categories) {
        return iVehiculeService.findByCategories(categories);
    }

    @GetMapping("/recherche/statut/{statut}/count")
    public long countByStatut(@PathVariable StatutVehicule statut) {
        return iVehiculeService.countByStatut(statut);
    }

    @GetMapping("/recherche/moins-chers")
    public List<VehiculeResumeDTO> findTop3MoinsChers() {
        return iVehiculeService.findTop3MoinsChers();
    }

    @GetMapping("/recherche/agence/{agenceId}")
    public List<VehiculeResumeDTO> findByAgence(@PathVariable Long agenceId) {
        return iVehiculeService.findByAgence(agenceId);
    }

    @GetMapping("/recherche/sans-agence")
    public List<VehiculeResumeDTO> findSansAgence() {
        return iVehiculeService.findSansAgence();
    }



}