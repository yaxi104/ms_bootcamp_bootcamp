package co.com.reactive.api.exception;

public enum ExceptionResponse {
    BAD_REQUEST_MESSAGE("The request contains invalid data. Please check the submitted fields and try again"),
    BOOTCAMP_ALREADY_EXISTS("Bootcamp with this name already exists");

    private String message;

    ExceptionResponse(String message) {
        this.message = message;
    }

    public String getMessage() {
        return this.message;
    }
}