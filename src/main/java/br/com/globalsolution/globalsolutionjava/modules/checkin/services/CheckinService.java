package br.com.globalsolution.globalsolutionjava.modules.checkin.services;

import br.com.globalsolution.globalsolutionjava.modules.auth.entities.User;
import br.com.globalsolution.globalsolutionjava.modules.checkin.dtos.CheckinCreateDTO;
import br.com.globalsolution.globalsolutionjava.modules.checkin.dtos.CheckinResponseDTO;
import br.com.globalsolution.globalsolutionjava.modules.checkin.entities.EmployeeCheckin;
import br.com.globalsolution.globalsolutionjava.modules.checkin.repositories.EmployeeCheckinRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CheckinService {

    @Autowired
    private EmployeeCheckinRepository checkinRepository;

    public CheckinResponseDTO createCheckin(CheckinCreateDTO createDTO, User user) {

        EmployeeCheckin newCheckin = EmployeeCheckin.builder()
                .user(user)
                .mood(createDTO.mood())
                .stress(createDTO.stress())
                .symptoms(createDTO.symptoms())
                .build();

        EmployeeCheckin savedCheckin = checkinRepository.save(newCheckin);

        return new CheckinResponseDTO(savedCheckin);
    }
}