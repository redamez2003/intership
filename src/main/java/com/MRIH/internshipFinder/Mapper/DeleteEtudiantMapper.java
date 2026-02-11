package com.MRIH.internshipFinder.Mapper;

import com.MRIH.internshipFinder.DTO.Response.DeleteEtudiantResponse;

public class DeleteEtudiantMapper {
    public static DeleteEtudiantResponse toResponse(String message,boolean success) {
        return new DeleteEtudiantResponse(message,success);
    }}
