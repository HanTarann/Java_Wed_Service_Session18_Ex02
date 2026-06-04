package ra.edu.security.principal;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import ra.edu.model.entity.User;
import ra.edu.repository.UserRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException("Email not found"));

        return CustomUserDetails.builder()
                .username(user.getEmail())
                .password(user.getPassword())
                .enabled(true)
                .authorities(List.of(new SimpleGrantedAuthority(user.getRole())))
                .build();
    }
}