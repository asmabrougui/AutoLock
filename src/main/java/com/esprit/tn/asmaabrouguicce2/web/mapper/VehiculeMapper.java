package com.esprit.tn.asmaabrouguicce2.web.mapper;

import com.esprit.tn.asmaabrouguicce2.Domain.Equipement;
import com.esprit.tn.asmaabrouguicce2.Domain.Vehicule;
//import com.esprit.tn.asmaabrouguicce2.web.dto.VehiculeDto;
import com.esprit.tn.asmaabrouguicce2.web.dto.VehiculeRequestDTO;
import com.esprit.tn.asmaabrouguicce2.web.dto.VehiculeResponseDTO;
import com.esprit.tn.asmaabrouguicce2.web.dto.VehiculeResumeDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

//@Mapper(componentModel = "spring")
//public interface VehiculeMapper {
    //@Mapping(source = "immatriculation", target = "immatriculation")
    //@Mapping(source = "marque", target = "marque")
    //@Mapping(source = "modele", target = "modele")
    //@Mapping(source = "agence.nom", target = "nomAgence")
    //@Mapping(source = "tarifJournalier", target = "tarif")
    //VehiculeDto toDto(Vehicule vehicule);

@Mapper(componentModel = "spring")
public interface VehiculeMapper {
    @Mapping(source = "idVehicule", target = "id")
    @Mapping(source = "categorieVehicule", target = "categorie")
    @Mapping(source = "agence.nom", target = "nomAgence")
    @Mapping(source = "equipements", target = "equipements")
    VehiculeResponseDTO toDto(Vehicule vehicule);
    @Mapping(source = "idVehicule", target = "id")
    VehiculeResumeDTO toResumeDto(Vehicule vehicule);

    List<VehiculeResumeDTO> toResumeDtoList(List<Vehicule> vehicules);

    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(source = "categorie", target = "categorieVehicule")
    @Mapping(target = "statut", constant = "DISPONIBLE")
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    @Mapping(target = "maintenances", ignore = true)
    Vehicule toEntity(VehiculeRequestDTO dto);

    default String toLibelle(Equipement equipement) {
        return equipement.getLibelle();
    }

}
