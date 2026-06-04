package ra.edu.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ra.edu.exception.BadRequestException;
import ra.edu.model.dto.request.LoginRequest;
import ra.edu.model.dto.request.RegisterRequest;
import ra.edu.model.dto.response.JWTResponse;
import ra.edu.model.entity.User;
import ra.edu.repository.UserRepository;
import ra.edu.security.jwt.JWTProvider;
import ra.edu.security.principal.CustomUserDetails;
import ra.edu.service.AuthService;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JWTProvider jwtProvider;

    @Override
    public User register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email đã tồn tại");
        }

        User user = User.builder()
                .email(request.getEmail())
                .phone(request.getPhone())
                .password(passwordEncoder.encode(request.getPassword()))
                .role("ROLE_USER")
                .build();

        return userRepository.save(user);
    }

    @Override
    public JWTResponse login(LoginRequest request) {

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getEmail(),
                                request.getPassword()
                        )
                );

        CustomUserDetails userDetails =
                (CustomUserDetails) authentication.getPrincipal();

        String accessToken =
                jwtProvider.generateToken(
                        userDetails.getUsername()
                );

        String refreshToken =
                jwtProvider.generateRefreshToken(
                        userDetails.getUsername()
                );

        return JWTResponse.builder()
                .username(userDetails.getUsername())
                .enabled(userDetails.isEnabled())
                .authorities(userDetails.getAuthorities())
                .token(accessToken)
                .refreshToken(refreshToken)
                .build();
    }
}