package com.MRIH.internshipFinder.Mapper;

import com.MRIH.internshipFinder.DTO.Request.RegisterRequest;
import com.MRIH.internshipFinder.DTO.Response.RegisterResponse;
import com.MRIH.internshipFinder.Model.Competence;
import com.MRIH.internshipFinder.Model.Etudiant;
import com.MRIH.internshipFinder.Model.Experience;

import java.util.List;
import java.util.stream.Collectors;

public class RegisterEtudiantMapper {

    public static Etudiant toEtudiant(RegisterRequest registerRequest) {
        System.out.println("RegisterRequest reçu : " + registerRequest);

        Etudiant etudiant = new Etudiant();
        etudiant.setNomComplet(registerRequest.getFullName());
        etudiant.setEmail(registerRequest.getEmail());
        etudiant.setPassword(registerRequest.getPassword());
        etudiant.setDateN(registerRequest.getDateN());
        etudiant.setVille(registerRequest.getVille());
        etudiant.setDomaine(registerRequest.getDomaine());
        etudiant.setImg_url(registerRequest.getPhoto());
        etudiant.setNationalite(registerRequest.getNationalite());
        etudiant.setNumeroDeTelephone(registerRequest.getTel());

        List<Competence> competences = registerRequest.getCompetences().stream()
                .map(competenceDTO -> new Competence(competenceDTO.getLibelle(), etudiant))
                .collect(Collectors.toList());
        etudiant.setCompetences(competences);

        List<Experience> experiences = registerRequest.getExperiences().stream()
                .map(experienceDTO -> new Experience(experienceDTO.getEntreprise(), experienceDTO.getTitre(),
                        experienceDTO.getDateDebut(), experienceDTO.getDateFin(), experienceDTO.getDescription(), etudiant))
                .collect(Collectors.toList());
        etudiant.setExperiences(experiences);

        return etudiant;
    }

    public static RegisterResponse toRegisterResponse(Etudiant etudiant) {
        return new RegisterResponse((long) etudiant.getId(), etudiant.getNomComplet(), etudiant.getEmail());
    }
}
