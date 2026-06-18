package com.coffee.fingan.handler;

import com.coffee.fingan.dto.response.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException ex, HttpServletRequest request){
        Map<String,String> errors  = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(err -> {
            errors.put(err.getField(),err.getDefaultMessage());
        });

        return buildResponse(HttpStatus.UNPROCESSABLE_ENTITY, "Validation failed", request, errors);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> handleTypeMismatch(MethodArgumentTypeMismatchException ex, HttpServletRequest request){
        String message = "Invalid value '" + ex.getValue() + "' for parameter '" + ex.getName() + "'";
        return buildResponse(HttpStatus.BAD_REQUEST,message,request,null);
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ErrorResponse> handleMissingServletRequestParameter(MissingServletRequestParameterException ex, HttpServletRequest request){
        return buildResponse(HttpStatus.BAD_REQUEST,ex.getMessage(),request,null);
    }

    @ExceptionHandler(Exception.class)
    public  ResponseEntity<ErrorResponse> handleException(Exception ex, HttpServletRequest request){
        return  buildResponse(HttpStatus.INTERNAL_SERVER_ERROR,"An unexpected error occurred: " + ex.getMessage(),request,null);
    }

    // helper response
    private ResponseEntity<ErrorResponse> buildResponse(HttpStatus status,String message,HttpServletRequest request, Map<String,String> errorFields){
        ErrorResponse body = ErrorResponse.builder()
                .status(status.value())
                .message(message)
                .timestamp(LocalDateTime.now())
                .path(request.getRequestURI())
                .fieldErrors(errorFields)
                .build();
        return ResponseEntity.status(status).body(body);
    }
}
