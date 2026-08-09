package com.TaskFlow.TaskFlowApi.common.exception;

import com.TaskFlow.TaskFlowApi.common.response.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

import java.util.stream.Collectors;

// Controlador para manejar excepciones globales
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Metodo para manejar errores de validación de DTOs con @Valid
     * Ejemplo: name vacío, email inválido, password inválida, roleId null, etc.
     *
     * @param ex
     * @return
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Object>> handleValidationErrors(
            MethodArgumentNotValidException ex
    ) {
        String errores = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ApiResponse<>("400", errores));
    }

    /**
     * Metodo para manejar validaciones en parametros del controller
     * Ejemplo: @Positive en @PathVariable id.
     *
     * @param ex
     * @return
     */
    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<ApiResponse<Object>> handleHandlerMethodValidation(
            HandlerMethodValidationException ex
    ) {
        String errores = ex.getAllErrors()
                .stream()
                .map(error -> error.getDefaultMessage())
                .collect(Collectors.joining(", "));

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ApiResponse<>("400", errores));
    }

    /**
     * Metodo para manejar cuando el body viene vacío o con JSON inválido.
     *
     * @param ex
     * @return
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResponse<Object>> handleHttpMessageNotReadable(
            HttpMessageNotReadableException ex
    ) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ApiResponse<>(
                        "400",
                        "El cuerpo de la petición es requerido o tiene formato inválido."
                ));
    }

    /**
     * Metodo para manejar excepciones de recursos no encontrados.
     * Maneja cualquier excepción que herede de NotFoundException.
     *
     * Ejemplo:
     * UserNotFoundException
     * RoleNotFoundException
     * ProjectNotFoundException
     *
     * @param ex
     * @return
     */
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleNotFound(
            NotFoundException ex
    ) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("404", ex.getMessage()));
    }

    /**
     * Metodo para manejar conflictos de datos.
     * Maneja cualquier excepción que herede de ConflictDataException.
     *
     * Ejemplo:
     * UserConflictDataException
     * UserDuplicateDataException
     * RoleConflictDataException
     * ProjectConflictDataException
     *
     * @param ex
     * @return
     */
    @ExceptionHandler(ConflictDataException.class)
    public ResponseEntity<ApiResponse<Object>> handleConflictData(
            ConflictDataException ex
    ) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ApiResponse<>("409", ex.getMessage()));
    }

    /**
     * Metodo para manejar excepciones generales 500.
     *
     * @param ex
     * @return
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleGeneralExeption(
            Exception ex
    ) {
        ex.printStackTrace();

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiResponse<>("500", ex.getMessage()));
    }
}