package com.shopee.example.shopee;

public class ApiResponse {

    private int code;
    private String message;

    // Constructor
    public ApiResponse(int code, String message) {
        this.code = code;
        this.message = message;
    }

    // Getter for code
    public int getCode() {
        return code;
    }

    // Getter for message (return String!)
    public String getMessage() {
        return message;
    }

    // Setter for code
    public void setCode(int code) {
        this.code = code;
    }

    // Setter for message
    public void setMessage(String message) {
        this.message = message;
    }
}