package com.MRIH.internshipFinder.Mapper;

import com.MRIH.internshipFinder.DTO.Request.CompetenceRequest;
import com.MRIH.internshipFinder.Model.Competence;
import com.MRIH.internshipFinder.Model.Etudiant;

public class CompetenceMapper {
    public static CompetenceRequest toRequest(Competence competence) {
        return new CompetenceRequest(competence.getLibelle());
    }

    public static Competence toEntity(CompetenceRequest competenceRequest, Etudiant etudiant) {
        return new Competence(competenceRequest.getLibelle(), etudiant);
    }
}
