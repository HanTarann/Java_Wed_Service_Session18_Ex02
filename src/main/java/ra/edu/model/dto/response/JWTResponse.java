package ra.edu.model.dto.response;

import lombok.*;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JWTResponse {
    private String username;
    private String fullName;
    private Boolean enabled;
    private Collection<? extends GrantedAuthority> authorities;
    private String token;
    private String refreshToken;
}