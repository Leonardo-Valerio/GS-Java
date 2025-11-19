package br.com.globalsolution.globalsolutionjava.modules.sensor.dtos;

import br.com.globalsolution.globalsolutionjava.modules.sensor.enums.SensorType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record SensorDataCreateDTO(
        @NotBlank
        String location,

        @NotNull
        SensorType type,

        @NotNull
        Double value
) {
}