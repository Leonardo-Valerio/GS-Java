package br.com.globalsolution.globalsolutionjava.modules.checkin.dtos;

import br.com.globalsolution.globalsolutionjava.modules.checkin.enums.MoodLevel;
import br.com.globalsolution.globalsolutionjava.modules.checkin.enums.StressLevel;
import jakarta.validation.constraints.NotNull;

public record CheckinCreateDTO(
        @NotNull
        MoodLevel mood,

        @NotNull
        StressLevel stress,

        String symptoms
) {
}