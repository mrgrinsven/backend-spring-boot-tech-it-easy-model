package nl.novi.techiteasy.model.controllers;

import nl.novi.techiteasy.model.exceptions.RecordNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ExceptionController {
    @ExceptionHandler(value = RecordNotFoundException.class)
    public ResponseEntity<Object> exception(RecordNotFoundException exception) {
        return new ResponseEntity<>(exception.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(value = IndexOutOfBoundsException.class)
    public ResponseEntity<Object> indexOutOfBoundsException(IndexOutOfBoundsException indexOutOfBoundsException) {
        return new ResponseEntity<>("Dit id staat niet in de database", HttpStatus.BAD_REQUEST);
    }
}
