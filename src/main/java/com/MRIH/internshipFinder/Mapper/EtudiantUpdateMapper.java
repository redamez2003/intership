package com.MRIH.internshipFinder.Mapper;

import com.MRIH.internshipFinder.DTO.Response.UpdateEtudiantResponse;
import com.MRIH.internshipFinder.Model.Etudiant;
import com.MRIH.internshipFinder.Model.Competence;
import com.MRIH.internshipFinder.DTO.Request.CompetenceRequest;

import java.util.stream.Collectors;

public class EtudiantUpdateMapper {


    public static UpdateEtudiantResponse toResponse(Etudiant etudiant) {
        return new UpdateEtudiantResponse(
                etudiant.getNomComplet(),
                etudiant.getEmail(),
                etudiant.getVille(),
                etudiant.getImg_url(),
                etudiant.getDomaine(),
                etudiant.getCompetences().stream()
                        .map(CompetenceMapper::toRequest)
                        .map(CompetenceRequest::getLibelle)
                        .collect(Collectors.toList()),

                etudiant.getDateinsc()
        );
    }
}
