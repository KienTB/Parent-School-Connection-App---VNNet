package VNNet.VNNet.exception;

import org.springframework.http.HttpStatus;

public enum ErrorCode {
    COMMON_INTERNAL_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "Unexpected internal server error"),
    COMMON_BAD_REQUEST(HttpStatus.BAD_REQUEST, "Bad request"),
    AUTH_INVALID_CREDENTIALS(HttpStatus.UNAUTHORIZED, "Invalid credentials"),
    AUTH_UNAUTHORIZED(HttpStatus.UNAUTHORIZED, "Unauthorized"),
    AUTH_FORBIDDEN(HttpStatus.FORBIDDEN, "Forbidden"),
    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "User not found"),
    STUDENT_NOT_FOUND(HttpStatus.NOT_FOUND, "Student not found"),
    VALIDATION_ERROR(HttpStatus.BAD_REQUEST, "Validation failed");

    private final HttpStatus status;
    private final String defaultMessage;

    ErrorCode(HttpStatus status, String defaultMessage) {
        this.status = status;
        this.defaultMessage = defaultMessage;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getDefaultMessage() {
        return defaultMessage;
    }
}
