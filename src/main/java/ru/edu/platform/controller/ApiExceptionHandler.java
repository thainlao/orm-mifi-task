package ru.edu.platform.controller;

import jakarta.validation.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.http.*;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import java.util.*;
import ru.edu.platform.service.DomainException;
@RestControllerAdvice
public class ApiExceptionHandler {
    public record ErrorBody(int status, String message, Map<String,String> fields) { }
    private ResponseEntity<ErrorBody> error(HttpStatus status, String message, Map<String,String> fields) { return ResponseEntity.status(status).body(new ErrorBody(status.value(),message,fields)); }
    @ExceptionHandler(DomainException.class) public ResponseEntity<ErrorBody> domain(DomainException e) { return error(e.getStatus(),e.getMessage(),Map.of()); }
    @ExceptionHandler(MethodArgumentNotValidException.class) public ResponseEntity<ErrorBody> validation(MethodArgumentNotValidException e) {
        Map<String,String> fields = new LinkedHashMap<>(); e.getBindingResult().getFieldErrors().forEach(f -> fields.putIfAbsent(f.getField(),f.getDefaultMessage())); return error(HttpStatus.BAD_REQUEST,"Validation failed",fields);
    }
    @ExceptionHandler({HandlerMethodValidationException.class,ConstraintViolationException.class,MethodArgumentTypeMismatchException.class}) public ResponseEntity<ErrorBody> parameters(Exception e) { return error(HttpStatus.BAD_REQUEST,"Invalid request parameters",Map.of()); }
    @ExceptionHandler(HttpMessageNotReadableException.class) public ResponseEntity<ErrorBody> json(HttpMessageNotReadableException e) { return error(HttpStatus.BAD_REQUEST,"Malformed JSON or invalid field type",Map.of()); }
    @ExceptionHandler(DataIntegrityViolationException.class) public ResponseEntity<ErrorBody> integrity(DataIntegrityViolationException e) { return error(HttpStatus.CONFLICT,"Duplicate value or referenced record cannot be deleted",Map.of()); }
    @ExceptionHandler(OptimisticLockingFailureException.class) public ResponseEntity<ErrorBody> lock(OptimisticLockingFailureException e) { return error(HttpStatus.CONFLICT,"Concurrent modification; reload and retry",Map.of()); }
}
