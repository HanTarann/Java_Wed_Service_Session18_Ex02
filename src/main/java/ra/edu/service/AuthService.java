package ra.edu.service;

import ra.edu.model.dto.request.LoginRequest;
import ra.edu.model.dto.request.RegisterRequest;
import ra.edu.model.dto.response.JWTResponse;
import ra.edu.model.entity.User;

public interface AuthService {
    User register(RegisterRequest request);
    JWTResponse login(LoginRequest request);
}