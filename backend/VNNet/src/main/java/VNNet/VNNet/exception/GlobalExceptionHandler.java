package VNNet.VNNet.exception;

import VNNet.VNNet.dto.response.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Map<String, String>>> handleValidationException(MethodArgumentNotValidException ex) {
        Map<String, String> fieldErrors = new LinkedHashMap<>();
        fieldErrors.put("code", ErrorCode.VALIDATION_ERROR.name());
        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            fieldErrors.put(error.getField(), error.getDefaultMessage());
        }

        ApiResponse<Map<String, String>> response = new ApiResponse<>(
                false,
                ErrorCode.VALIDATION_ERROR.getDefaultMessage(),
                fieldErrors
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(AppException.class)
    public ResponseEntity<ApiResponse<Map<String, String>>> handleAppException(AppException ex) {
        Map<String, String> errorPayload = new LinkedHashMap<>();
        errorPayload.put("code", ex.getErrorCode().name());

        String message = ex.getMessage() == null || ex.getMessage().isBlank()
                ? ex.getErrorCode().getDefaultMessage()
                : ex.getMessage();

        ApiResponse<Map<String, String>> response = new ApiResponse<>(
                false,
                message,
                errorPayload
        );
        return ResponseEntity.status(ex.getStatus()).body(response);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<Map<String, String>>> handleIllegalArgumentException(IllegalArgumentException ex) {
        Map<String, String> errorPayload = new LinkedHashMap<>();
        errorPayload.put("code", ErrorCode.COMMON_BAD_REQUEST.name());

        ApiResponse<Map<String, String>> response = new ApiResponse<>(
                false,
                ex.getMessage() == null || ex.getMessage().isBlank()
                        ? ErrorCode.COMMON_BAD_REQUEST.getDefaultMessage()
                        : ex.getMessage(),
                errorPayload
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ApiResponse<Map<String, String>>> handleAuthenticationException(AuthenticationException ex) {
        Map<String, String> errorPayload = new LinkedHashMap<>();
        errorPayload.put("code", ErrorCode.AUTH_UNAUTHORIZED.name());

        ApiResponse<Map<String, String>> response = new ApiResponse<>(
                false,
                ErrorCode.AUTH_UNAUTHORIZED.getDefaultMessage(),
                errorPayload
        );
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiResponse<Map<String, String>>> handleAccessDeniedException(AccessDeniedException ex) {
        Map<String, String> errorPayload = new LinkedHashMap<>();
        errorPayload.put("code", ErrorCode.AUTH_FORBIDDEN.name());

        ApiResponse<Map<String, String>> response = new ApiResponse<>(
                false,
                ErrorCode.AUTH_FORBIDDEN.getDefaultMessage(),
                errorPayload
        );
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Map<String, String>>> handleUnexpectedException(Exception ex) {
        Map<String, String> errorPayload = new LinkedHashMap<>();
        errorPayload.put("code", ErrorCode.COMMON_INTERNAL_ERROR.name());

        ApiResponse<Map<String, String>> response = new ApiResponse<>(
                false,
                ErrorCode.COMMON_INTERNAL_ERROR.getDefaultMessage(),
                errorPayload
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}
