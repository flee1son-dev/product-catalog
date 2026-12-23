package dev.flee1son.productcatalog.web;

import dev.flee1son.productcatalog.web.exceptions.InsufficientStockException;
import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionHandler {
    private final Logger log  = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ServerErrorDto> handleValidationException(MethodArgumentNotValidException e) {
        log.error("Validation exception", e);

        String detailedMessage = e.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));
        var errorDto =  new ServerErrorDto(
                "Validation Exception",
                detailedMessage,
                LocalDateTime.now()
        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorDto);
    }

    @ExceptionHandler({
            IllegalArgumentException.class,
            IllegalStateException.class,
    })
    public ResponseEntity<ServerErrorDto> handleIllegalArgumentException(Exception e){
        log.error("Validation exception: IllegalArgumentException");

        var errorDto = new ServerErrorDto(
                "Validation exception",
                e.getMessage(),
                LocalDateTime.now()
        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorDto);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ServerErrorDto> handleGenericException(
            Exception e
    ) {
        log.error("Got server exception", e);
        var errorDto =  new ServerErrorDto(
                "Ошибка валидации запроса",
                e.getMessage(),
                LocalDateTime.now()
        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorDto);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ServerErrorDto> handleNotFoundException(
            EntityNotFoundException e
    ){
        var errorDto =  new ServerErrorDto(
                "Entity not found",
                e.getMessage(),
                LocalDateTime.now()
        );

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(errorDto);
    }

    @ExceptionHandler({
            EntityExistsException.class,
            InsufficientStockException.class
    })
    public ResponseEntity<ServerErrorDto> handleExistsException(Exception e){
        log.error("Got exists exception");
        var errorDto =  new ServerErrorDto(
                "An entity with this SKU already exists",
                e.getMessage(),
                LocalDateTime.now()
        );

        return ResponseEntity.status(409).body(errorDto);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ServerErrorDto> handleAuthorizationException(AccessDeniedException e){
        log.error("Got authorization exception");
        var errorDto = new ServerErrorDto(
                "Authorization exception",
                e.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(errorDto);
    }

}
