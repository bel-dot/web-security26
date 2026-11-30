package chnu.edu.websecurity26.user;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final PasswordEncoder passwordEncoder;

    private final UserRepository repository;

    @PostConstruct
    void init() {
        User user = User.builder()
                .id("1")
                .firstName("Flynn")
                .lastName("Taggart")
                .username("Fly")
                .email("doom@mail.com")
                .password(passwordEncoder.encode("admin"))
                .enabled(true)
                .accountLocked(false)
                .roles(List.of(Role.ADMIN))
                .build();
        repository.save(user);

        User user2 = User.builder()
                .id("2")
                .firstName("John")
                .lastName("Smith")
                .username("Intern")
                .email("arc666@mail.com")
                .password(passwordEncoder.encode("123"))
                .enabled(true)
                .accountLocked(false)
                .roles(List.of(Role.USER))
                .build();
        repository.save(user2);

        User bob = User.builder()
                .id("3")
                .firstName("Robert")
                .lastName("Reynolds")
                .username("bob")
                .email("sentry@mail.com")
                .password(passwordEncoder.encode("Th3V01d"))
                .enabled(true)
                .accountLocked(false)
                .roles(List.of(Role.ADMIN, Role.SUPERADMIN, Role.USER))
                .build();
        repository.save(bob);
    }

    @Override
    @Transactional
    public UserDetails loadUserByUsername(String identifier) throws UsernameNotFoundException {
        return repository.findByUsernameOrEmail(identifier, identifier)
                .orElseThrow(() -> new UsernameNotFoundException("username or email not found"));
    }
}
