package br.com.globalsolution.globalsolutionjava.modules.auth.services;

import br.com.globalsolution.globalsolutionjava.modules.auth.dtos.LoginRequestDTO;
import br.com.globalsolution.globalsolutionjava.modules.auth.dtos.LoginResponseDTO;
import br.com.globalsolution.globalsolutionjava.modules.auth.dtos.RegisterUserDTO;
import br.com.globalsolution.globalsolutionjava.modules.auth.entities.User;
import br.com.globalsolution.globalsolutionjava.modules.auth.repositories.UserRepository;
import br.com.globalsolution.globalsolutionjava.shared.exceptions.BusinessException;
import br.com.globalsolution.globalsolutionjava.shared.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public void register(RegisterUserDTO registerUserDTO) {
        if (userRepository.findByEmail(registerUserDTO.email()).isPresent()) {
            throw new BusinessException("Email already in use");
        }

        String hashedPassword = passwordEncoder.encode(registerUserDTO.password());

        User newUser = User.builder()
                .name(registerUserDTO.name())
                .email(registerUserDTO.email())
                .password(hashedPassword)
                .role(registerUserDTO.role())
                .build();

        userRepository.save(newUser);
    }

    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {
        var usernamePassword = new UsernamePasswordAuthenticationToken(
                loginRequestDTO.email(),
                loginRequestDTO.password()
        );

        Authentication auth = authenticationManager.authenticate(usernamePassword);

        User user = (User) auth.getPrincipal();
        String token = jwtTokenProvider.generateToken(user);

        return new LoginResponseDTO(token);
    }
}