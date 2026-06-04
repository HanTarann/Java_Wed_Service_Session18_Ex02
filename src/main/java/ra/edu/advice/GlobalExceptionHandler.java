package ra.edu.advice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ra.edu.exception.BadRequestException;
import ra.edu.exception.UnauthorizedException;
import ra.edu.model.dto.response.ApiDataResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiDataResponse<?>> handleBadRequest(
            BadRequestException ex
    ){

        return ResponseEntity.badRequest().body(
                ApiDataResponse.builder()
                        .success(false)
                        .message(ex.getMessage())
                        .httpStatus(HttpStatus.BAD_REQUEST)
                        .build()
        );
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<ApiDataResponse<?>> handleUnauthorized(
            UnauthorizedException ex
    ){

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(
                        ApiDataResponse.builder()
                                .success(false)
                                .message(ex.getMessage())
                                .httpStatus(HttpStatus.UNAUTHORIZED)
                                .build()
                );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiDataResponse<?>> handleException(
            Exception ex
    ){

        return ResponseEntity.internalServerError()
                .body(
                        ApiDataResponse.builder()
                                .success(false)
                                .message(ex.getMessage())
                                .httpStatus(HttpStatus.INTERNAL_SERVER_ERROR)
                                .build()
                );
    }
}