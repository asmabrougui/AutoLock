package com.esprit.tn.asmaabrouguicce2.web.dto;

import com.esprit.tn.asmaabrouguicce2.Domain.CategorieVehicule;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.math.BigDecimal;

public record VehiculeRequestDTO(
        @NotBlank(message = "l'immatriculation est obligatoire")
        @Pattern(regexp = "^\\d{1,3}TU\\d{1,4}$", message = "Format attendu : 120TU1001")
        String immatriculation,

        @NotBlank(message = "la marque est obligatoire")
        String marque,

        @NotBlank(message = "le modele est obligatoire")
        String modele,

        @NotNull(message = "la categorie est obligatoire")
        CategorieVehicule categorie,

        @NotNull(message = "le tarif est obligatoire")
        @NotNull(message = "le tarif doit etre positif")
        BigDecimal tarifJournalier,

        @NotNull(message = "lagence est obligatoire")
        Long agenceId)
{

}


