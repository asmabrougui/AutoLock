package com.esprit.tn.asmaabrouguicce2.web.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VehiculeDto {
    @NotNull(message = "le champs immatriculation est obligatoire")
    private String immatriculation;
    @NotNull(message = "la marque ne doit pas etre vide")
    private String marque;
    private String modele;
    private String nomAgence;
    @NotNull(message = "tarif obligatoire")
    @NotNull(message = "tarif doit etre positif")
    private String tarif;
}
