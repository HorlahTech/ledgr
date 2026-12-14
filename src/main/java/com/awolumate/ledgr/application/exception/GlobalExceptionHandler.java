package com.awolumate.ledgr.application.exception;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Object> handleNotFound(NotFoundException ex) {
        String details = ex.getMessage();

        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, details);
        problemDetail.setTitle("NOT_FOUND");

        problemDetail.setProperty("timestamp", Instant.now());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(problemDetail);
    }

    @ExceptionHandler(ViolatedException.class)
    public ResponseEntity<Object> handleBusinessRule(ViolatedException ex) {
        String details = ex.getMessage();

        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, details);
        problemDetail.setTitle("BAD_REQUEST");

        problemDetail.setProperty("timestamp", Instant.now());
        return ResponseEntity.status(ex.getStatus())
                .body(problemDetail);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseModel> handleUnexpected(Exception ex) {

        return ResponseEntity.internalServerError()
                .body(new ErrorResponseModel("INTERNAL_ERROR", " An unexpected error occurred, "));
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
            HttpHeaders headers, HttpStatusCode status, WebRequest request) {

        Map<String, String> errors = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(e -> errors.putIfAbsent(e.getField(), e.getDefaultMessage()));

        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(ex.getStatusCode(), "Invalid Argument");
        ;
        problemDetail.setTitle("Bad request");
        problemDetail.setProperty("error", errors);
        problemDetail.setInstance(ex.getBody().getInstance());
        problemDetail.setProperty("timestamp", Instant.now());
        return ResponseEntity.status(status.value()).body(problemDetail);
    }

    @ExceptionHandler(InvalidAccessException.class)
    public ResponseEntity<Object> handleBusinessRule(InvalidAccessException ex) {
        String details = ex.getMessage();

        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatusCode.valueOf(403), details);
        problemDetail.setTitle("INVALID_ACCESS");
        problemDetail.setProperty("error", details);
        problemDetail.setProperty("timestamp", Instant.now());
        return ResponseEntity.status(HttpStatusCode.valueOf(403))
                .body(problemDetail);
    }

    @ExceptionHandler(AuthException.class)
    public ResponseEntity<Object> handleAuthException(AuthException ex) {
        String details = ex.getMessage();

        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatusCode.valueOf(403), details);
        problemDetail.setTitle("UNAUTHORIZED");
        problemDetail.setProperty("error", details);
        problemDetail.setProperty("timestamp", Instant.now());
        return ResponseEntity.status(HttpStatusCode.valueOf(401))
                .body(problemDetail);
    }

}
