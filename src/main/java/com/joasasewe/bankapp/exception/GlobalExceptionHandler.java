package com.joasasewe.bankapp.exception;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.joasasewe.bankapp.dto.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static  final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

@ExceptionHandler(IllegalArgumentException.class)
public ResponseEntity<ApiResponse<Void>> handleIllegalArgument(IllegalArgumentException ex){
    return ResponseEntity.badRequest()
                .body(ApiResponse.error(HttpStatus.BAD_REQUEST.value(), ex.getMessage()));
}

@ExceptionHandler(MethodArgumentNotValidException.class)
public ResponseEntity<ApiResponse<Void>> handleValidation(MethodArgumentNotValidException exception){
    String message = exception.getBindingResult()
                                .getFieldErrors()
                                .stream().
                                findFirst()
                                .map(FieldError::getDefaultMessage)
                                .orElse("Validation failed");
    return ResponseEntity.badRequest().body(ApiResponse.error(HttpStatus.BAD_REQUEST.value(), message));
}

@ExceptionHandler(HttpMessageNotReadableException.class)
public ResponseEntity<ApiResponse<Void>> handleUnreadableBody(HttpMessageNotReadableException exception){
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
        ApiResponse.error(HttpStatus.BAD_REQUEST.value(),"Invalid request body"));
    
}

@ExceptionHandler(BadCredentialsException.class)
public ResponseEntity<ApiResponse<Void>> handleBadCredentials(BadCredentialsException exception){
    return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
        ApiResponse.error(HttpStatus.UNAUTHORIZED.value(),"Invalid username or password"
    ));
}

@ExceptionHandler(AuthenticationException.class)
public ResponseEntity<ApiResponse<Void>> handleAuthentication(AuthenticationException ex){
    return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
        ApiResponse.error(HttpStatus.UNAUTHORIZED.value(),"Authentication failed"
    ));
}

@ExceptionHandler(Exception.class)
public ResponseEntity<ApiResponse<Void>> handleException(Exception ex){
    log.error("Unhandled exception", ex);
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
        ApiResponse.error(HttpStatus.INTERNAL_SERVER_ERROR.value(),"An unexpected error occured"
    ));
}

@ExceptionHandler(UsernameAlreadyExistsException.class)
public ResponseEntity<ApiResponse<Void>> handleDuplicateUsername(UsernameAlreadyExistsException exception){
    return ResponseEntity.status(HttpStatus.CONFLICT)
            .body(ApiResponse.error(HttpStatus.CONFLICT.value(), exception.getMessage()));
}

@ExceptionHandler(DataIntegrityViolationException.class)
public ResponseEntity<ApiResponse<Void>> handleDataIntegrityViolation(DataIntegrityViolationException exception){
    log.warn("Data integrity violation", exception);
    return ResponseEntity.status(HttpStatus.CONFLICT)
            .body(
                ApiResponse.error(HttpStatus.CONFLICT.value(),"Request conflicts with existing data"));
}
}
