package ra.edu.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.model.dto.request.LoginRequest;
import ra.edu.model.dto.request.RegisterRequest;
import ra.edu.model.dto.response.ApiDataResponse;
import ra.edu.model.dto.response.JWTResponse;
import ra.edu.model.entity.User;
import ra.edu.service.AuthService;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiDataResponse<User>> register(
            @Valid @RequestBody RegisterRequest request
    ) {

        User user = authService.register(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        new ApiDataResponse<>(
                                true,
                                "Đăng ký tài khoản thành công",
                                user,
                                null,
                                HttpStatus.CREATED
                        )
                );
    }

    @PostMapping("/login")
    public ResponseEntity<ApiDataResponse<JWTResponse>> login(
            @Valid @RequestBody LoginRequest request
    ) {

        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        true,
                        "Đăng nhập thành công",
                        authService.login(request),
                        null,
                        HttpStatus.OK
                ),
                HttpStatus.OK
        );
    }
}