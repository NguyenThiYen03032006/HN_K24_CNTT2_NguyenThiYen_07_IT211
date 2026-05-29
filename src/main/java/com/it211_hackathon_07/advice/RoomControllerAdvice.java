package com.it211_hackathon_07.advice;

import com.it211_hackathon_07.exception.RoomExist;
import com.it211_hackathon_07.exception.RoomNotFound;
import com.it211_hackathon_07.model.dto.response.ApiDataResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;
import java.util.TreeMap;

@RestControllerAdvice
@Slf4j
public class RoomControllerAdvice {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiDataResponse<Map<String, String>>> handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
        Map<String, String> erros = new TreeMap<>();
        for (FieldError fieldError : ex.getFieldErrors()) {
            erros.put(fieldError.getField(), fieldError.getDefaultMessage());
        }
        log.warn("Loi: {}", erros);
        return new ResponseEntity<>(new ApiDataResponse<>(
                false,
                "Loi xac thuc du lieu",
                null,
                erros,
                HttpStatus.BAD_REQUEST
        ), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(RoomExist.class)
    public ResponseEntity<ApiDataResponse<String>> handleMedicationExist(RoomExist ex) {
        log.warn("Loi: {}", ex.getLocalizedMessage());
        return new ResponseEntity<>(new ApiDataResponse<>(
                false,
                "Loi : trung lap",
                null,
                ex.getLocalizedMessage(),
                HttpStatus.BAD_REQUEST
        ), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(RoomNotFound.class)
    public ResponseEntity<ApiDataResponse<String>> handleMedicationNotFound(RoomNotFound ex) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                false,
                "Loi: Khong tim thay phong",
                null,
                ex.getLocalizedMessage(),
                HttpStatus.NOT_FOUND
        ), HttpStatus.NOT_FOUND);
    }

}
