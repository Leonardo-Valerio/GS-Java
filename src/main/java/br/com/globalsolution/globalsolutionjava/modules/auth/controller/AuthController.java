package br.com.globalsolution.globalsolutionjava.modules.auth.controllers;

import br.com.globalsolution.globalsolutionjava.modules.auth.dtos.LoginRequestDTO;
import br.com.globalsolution.globalsolutionjava.modules.auth.dtos.LoginResponseDTO;
import br.com.globalsolution.globalsolutionjava.modules.auth.dtos.RegisterUserDTO;
import br.com.globalsolution.globalsolutionjava.modules.auth.services.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody @Valid RegisterUserDTO registerUserDTO) {
        authService.register(registerUserDTO);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody @Valid LoginRequestDTO loginRequestDTO) {
        LoginResponseDTO response = authService.login(loginRequestDTO);
        return ResponseEntity.ok(response);
    }
}