package br.com.globalsolution.globalsolutionjava.modules.sensor.dtos;

import br.com.globalsolution.globalsolutionjava.modules.sensor.entities.SensorData;
import br.com.globalsolution.globalsolutionjava.modules.sensor.enums.SensorType;

import java.time.LocalDateTime;
import java.util.UUID;

public record SensorDataResponseDTO(
        UUID id,
        LocalDateTime timestamp,
        String location,
        SensorType type,
        Double value
) {
    public SensorDataResponseDTO(SensorData data) {
        this(
                data.getId(),
                data.getTimestamp(),
                data.getLocation(),
                data.getType(),
                data.getValue()
        );
    }
}