package br.com.globalsolution.globalsolutionjava.modules.sensor.services;

import br.com.globalsolution.globalsolutionjava.modules.sensor.dtos.SensorDataCreateDTO;
import br.com.globalsolution.globalsolutionjava.modules.sensor.dtos.SensorDataResponseDTO;
import br.com.globalsolution.globalsolutionjava.modules.sensor.entities.SensorData;
import br.com.globalsolution.globalsolutionjava.modules.sensor.repositories.SensorDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SensorDataService {

    @Autowired
    private SensorDataRepository sensorDataRepository;

    public SensorDataResponseDTO createSensorData(SensorDataCreateDTO createDTO) {
        SensorData newData = SensorData.builder()
                .location(createDTO.location())
                .type(createDTO.type())
                .value(createDTO.value())
                .build();

        SensorData savedData = sensorDataRepository.save(newData);

        return new SensorDataResponseDTO(savedData);
    }
}