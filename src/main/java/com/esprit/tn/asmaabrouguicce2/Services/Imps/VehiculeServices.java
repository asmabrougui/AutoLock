package com.esprit.tn.asmaabrouguicce2.Services.Imps;

import com.esprit.tn.asmaabrouguicce2.Domain.*;
import com.esprit.tn.asmaabrouguicce2.Repository.IAgenceRepository;
import com.esprit.tn.asmaabrouguicce2.Repository.IEquipementRepository;
import com.esprit.tn.asmaabrouguicce2.Repository.IVehiculeRepository;
import com.esprit.tn.asmaabrouguicce2.Services.IVehiculeService;
import com.esprit.tn.asmaabrouguicce2.web.dto.NbVehiculesAgenceDTO;
import com.esprit.tn.asmaabrouguicce2.web.dto.VehiculeRequestDTO;
import com.esprit.tn.asmaabrouguicce2.web.dto.VehiculeResponseDTO;
import com.esprit.tn.asmaabrouguicce2.web.dto.VehiculeResumeDTO;
import com.esprit.tn.asmaabrouguicce2.web.mapper.VehiculeMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class VehiculeServices implements IVehiculeService {

    private final IVehiculeRepository iVehiculeRepository;
    private final IAgenceRepository iAgenceRepository;
    private final IEquipementRepository iEquipementRepository;
    private final VehiculeMapper vehiculeMapper;

    @Override
    public Vehicule addVehicule(Vehicule vehicule) {
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional(readOnly = true)
    public Vehicule getVehicule(Long id) {
        return iVehiculeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException());
    }

    @Override
    public Vehicule updateVehicule(Vehicule vehicule) {
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteVehicule(Long id) {
        iVehiculeRepository.deleteById(id);
    }

    @Override
    public List<Vehicule> getAllVehicules() {
        return iVehiculeRepository.findAll();
    }

    @Override
    public Vehicule assignToAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = getVehicule(idVehicule);
        Agence agence = iAgenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException());
        vehicule.setAgence(agence);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule assignToEquipements(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = getVehicule(idVehicule);
        Equipement equipement = iEquipementRepository.findById(idEquipement)
                .orElseThrow(() -> new EntityNotFoundException());
        vehicule.getEquipements().add(equipement);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule unassignFromAgence(Long idVehicule) {
        Vehicule vehicule = getVehicule(idVehicule);
        vehicule.setAgence(null);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule unassignEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = getVehicule(idVehicule);
        Equipement equipement = iEquipementRepository.findById(idEquipement)
                .orElseThrow(() -> new EntityNotFoundException());
        vehicule.getEquipements().remove(equipement);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule addVehiculeAndAssignToAgence(Vehicule vehicule, Long agenceId) {
        Agence agence = iAgenceRepository.findById(agenceId)
                .orElseThrow(() -> new EntityNotFoundException());
        vehicule.setAgence(agence);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public List<Vehicule> afficherVehiculesParCategorie(CategorieVehicule categorie) {
        return iVehiculeRepository.findByCategorieVehicule(categorie);
    }

    @Override
    public List<Vehicule> afficherVehiculesParCategorieEtTarif(CategorieVehicule categorie,
                                                               BigDecimal min,
                                                               BigDecimal max) {
        return iVehiculeRepository.findByCategorieVehiculeAndTarifJournalierBetween(categorie, min, max);
    }

    @Scheduled(cron = "0 0 8 2 * 1")
    @Override
    public void alert() {
        log.info("ALERT");
    }

    @Override
    @Transactional(readOnly = true)
    public VehiculeResponseDTO findById(Long id) {
        Vehicule vehicule = iVehiculeRepository.findByIdAvecEquipements(id)
                .orElseThrow(() -> new EntityNotFoundException("Véhicule introuvable"));
        return vehiculeMapper.toDto(vehicule);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findAll() {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findAll());
    }

    @Override
    @Transactional
    public VehiculeResponseDTO create(VehiculeRequestDTO dto) {
        // K6 : refuser une immatriculation déjà utilisée
        if (iVehiculeRepository.existsByImmatriculation(dto.immatriculation())) {
            throw new IllegalArgumentException("Immatriculation déjà utilisée");
        }
        Vehicule vehicule = vehiculeMapper.toEntity(dto);
        Agence agence = iAgenceRepository.findById(dto.agenceId())
                .orElseThrow(() -> new EntityNotFoundException("Agence introuvable"));
        vehicule.setAgence(agence);
        return vehiculeMapper.toDto(iVehiculeRepository.save(vehicule));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByMarque(String marque) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByMarque(marque));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByCategorieVehiculeAndStatut(categorie, statut));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByTarifEntre(BigDecimal min, BigDecimal max) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByTarifJournalierBetweenOrderByTarifJournalierAsc(min, max));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByModeleContenant(String motCle) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByModeleContainingIgnoreCase(motCle));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByCategories(List<CategorieVehicule> categories) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByCategorieVehiculeIn(categories));
    }

    @Override
    @Transactional(readOnly = true)
    public long countByStatut(StatutVehicule statut) {
        return iVehiculeRepository.countByStatut(statut);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findTop3MoinsChers() {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findTop3ByOrderByTarifJournalierAsc());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByAgence(Long agenceId) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByAgence_IdAgence(agenceId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findSansAgence() {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByAgenceIsNull());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByVilleAgence(String ville) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByVilleAgence(ville));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByEquipement(String libelle) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByEquipement(libelle));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findAvecAuMoinsNEquipements(n));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findReservesParClient(Long clientId) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findReservesParClient(clientId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findJamaisReserves() {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findJamaisReserves());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findEnMaintenanceLe(LocalDate date) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findEnMaintenanceLe(date));
    }

    @Override
    @Transactional(readOnly = true)
    public List<NbVehiculesAgenceDTO> compterParAgence() {
        return iVehiculeRepository.compterParAgence();
    }
}