package br.com.globalsolution.globalsolutionjava.modules.checkin.controllers;

import br.com.globalsolution.globalsolutionjava.modules.auth.entities.User;
import br.com.globalsolution.globalsolutionjava.modules.checkin.dtos.CheckinCreateDTO;
import br.com.globalsolution.globalsolutionjava.modules.checkin.dtos.CheckinResponseDTO;
import br.com.globalsolution.globalsolutionjava.modules.checkin.services.CheckinService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/checkins")
public class CheckinController {

    @Autowired
    private CheckinService checkinService;

    @PostMapping
    public ResponseEntity<CheckinResponseDTO> create(
            @RequestBody @Valid CheckinCreateDTO createDTO,
            @AuthenticationPrincipal User user
    ) {
        CheckinResponseDTO response = checkinService.createCheckin(createDTO, user);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}