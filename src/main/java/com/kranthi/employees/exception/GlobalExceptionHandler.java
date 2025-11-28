package com.kranthi.employees.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {



        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<APIError> handleValidation(MethodArgumentNotValidException ex, HttpServletRequest req){


            String msg = ex.getBindingResult().getFieldErrors()
                    .stream().map(e -> e.getField() + ": " + e.getDefaultMessage())
                    .collect(Collectors.joining(", "));

            APIError apiError = APIError.builder()
                    .timestamp(LocalDateTime.now())
                    .status(HttpStatus.BAD_REQUEST.value())
                    .error("Validation failed")
                    .message(msg)
                    .path(req.getRequestURI())
                    .build();

            //return ResponseEntity.badRequest().body(apiError);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiError);

        }


        @ExceptionHandler({IllegalArgumentException.class})
        public ResponseEntity<APIError> handleBadRequestException(RuntimeException ex, HttpServletRequest req){

            APIError apiError = APIError.builder()
                    .timestamp(LocalDateTime.now())
                    .status(HttpStatus.BAD_REQUEST.value())
                    .error("Bad Request")
                    .message(ex.getMessage())
                    .path(req.getRequestURI())
                    .build();

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiError);

        }


        @ExceptionHandler({NoSuchElementException.class})
        public ResponseEntity<APIError> handleNotFoundException(NoSuchElementException ex, HttpServletRequest req){

            APIError apiError = APIError.builder()
                    .timestamp(LocalDateTime.now())
                    .status(HttpStatus.NOT_FOUND.value())
                    .error("Not Found")
                    .message(ex.getMessage())
                    .path(req.getRequestURI())
                    .build();

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiError);
        }

        @ExceptionHandler(Exception.class)
        public ResponseEntity<APIError> handleAllException(Exception ex, HttpServletRequest req){

            APIError apiError = APIError.builder()
                    .timestamp(LocalDateTime.now())
                    .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                    .error("Internal Server Error")
                    .message(ex.getMessage())
                    .path(req.getRequestURI())
                    .build();

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(apiError);
        }




}
