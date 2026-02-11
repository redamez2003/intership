package com.MRIH.internshipFinder.DTO.Response;

public class DeleteEtudiantResponse {
    private String message;
    private boolean success;


    public DeleteEtudiantResponse(String message,boolean success) {
        this.message = message;
        this.success=success;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
