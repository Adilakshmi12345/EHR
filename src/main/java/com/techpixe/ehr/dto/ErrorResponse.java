package com.techpixe.ehr.dto;

class ErrorResponse {
    private String error;
    private String message;

    public ErrorResponse(String error, String message) {
        this.error = error;
        this.message = message;
    }

    // Getters
    public String getError() { return error; }
    public String getMessage() { return message; }
}
