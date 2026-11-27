package ru.edu.platform.service;

import org.springframework.http.HttpStatus;
public class DomainException extends RuntimeException {
    private final HttpStatus status;
    public DomainException(HttpStatus status, String message) { super(message); this.status = status; }
    public HttpStatus getStatus() { return status; }
    public static DomainException missing(String entity, Long id) { return new DomainException(HttpStatus.NOT_FOUND, entity + " not found: " + id); }
    public static DomainException invalid(String message) { return new DomainException(HttpStatus.BAD_REQUEST, message); }
    public static DomainException conflict(String message) { return new DomainException(HttpStatus.CONFLICT, message); }
    public static DomainException forbidden(String message) { return new DomainException(HttpStatus.FORBIDDEN, message); }
}
