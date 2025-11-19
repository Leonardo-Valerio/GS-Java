package br.com.globalsolution.globalsolutionjava.modules.checkin.dtos;

import br.com.globalsolution.globalsolutionjava.modules.checkin.entities.EmployeeCheckin;
import br.com.globalsolution.globalsolutionjava.modules.checkin.enums.MoodLevel;
import br.com.globalsolution.globalsolutionjava.modules.checkin.enums.StressLevel;

import java.time.LocalDateTime;
import java.util.UUID;

public record CheckinResponseDTO(
        UUID id,
        LocalDateTime timestamp,
        MoodLevel mood,
        StressLevel stress,
        String symptoms,
        UUID userId
) {
    public CheckinResponseDTO(EmployeeCheckin checkin) {
        this(
                checkin.getId(),
                checkin.getTimestamp(),
                checkin.getMood(),
                checkin.getStress(),
                checkin.getSymptoms(),
                checkin.getUser().getId()
        );
    }
}