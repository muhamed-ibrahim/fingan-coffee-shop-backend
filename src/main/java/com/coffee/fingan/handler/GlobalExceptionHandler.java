package com.coffee.fingan.handler;

import com.coffee.fingan.shared.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> handleValidationException(MethodArgumentNotValidException ex, HttpServletRequest request){
        Map<String,String> errors  = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(err -> {
            errors.put(err.getField(),err.getDefaultMessage());
        });

        return ApiResponse.error("Validation failed",errors,request.getRequestURI(),HttpStatus.UNPROCESSABLE_ENTITY);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Object> handleTypeMismatch(MethodArgumentTypeMismatchException ex, HttpServletRequest request){
        String message = "Invalid value '" + ex.getValue() + "' for parameter '" + ex.getName() + "'";
        return  ApiResponse.error(message,null,request.getRequestURI(),HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<Object> handleMissingServletRequestParameter(MissingServletRequestParameterException ex, HttpServletRequest request){
        return  ApiResponse.error(ex.getMessage(),null,request.getRequestURI(),HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Object> handleResponseStatusException(
            ResponseStatusException ex,
            HttpServletRequest request
    ) {
        return ApiResponse.error(
                ex.getReason(),
                null,
                request.getRequestURI(),
                HttpStatus.valueOf(ex.getStatusCode().value())
        );
    }


    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<Object> handleBadCredentials(BadCredentialsException ex, HttpServletRequest request) {
        return ApiResponse.error(
                "Invalid email or password",
                null,
                request.getRequestURI(),
                HttpStatus.UNAUTHORIZED
        );
    }



    @ExceptionHandler(Exception.class)
    public  ResponseEntity<Object> handleException(Exception ex, HttpServletRequest request){
        return  ApiResponse.error(ex.getMessage(),null,request.getRequestURI(),HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
