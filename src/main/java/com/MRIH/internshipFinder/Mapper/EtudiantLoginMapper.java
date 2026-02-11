package com.MRIH.internshipFinder.Mapper;

import com.MRIH.internshipFinder.DTO.Response.LoginResponse;
import com.MRIH.internshipFinder.Model.Etudiant;

public class EtudiantLoginMapper {
    public static LoginResponse toResponse(Etudiant etudiant) {
        return new LoginResponse(etudiant.getId(),etudiant.getEmail(), etudiant.getEmail(), etudiant.getNomComplet());
    }
}
