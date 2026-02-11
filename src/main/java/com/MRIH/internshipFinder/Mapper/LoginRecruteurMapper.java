package com.MRIH.internshipFinder.Mapper;

import com.MRIH.internshipFinder.DTO.Response.LoginResponse;
import com.MRIH.internshipFinder.DTO.Response.RecruteurLoginResponse;
import com.MRIH.internshipFinder.Model.Etudiant;
import com.MRIH.internshipFinder.Model.Recruteur;

public class LoginRecruteurMapper {
    public static RecruteurLoginResponse toResponse(Recruteur rec) {
        return new RecruteurLoginResponse(rec.getEmail(),rec.getUsername());
    }

}
