package br.com.globalsolution.globalsolutionjava.modules.sensor.controllers;

import br.com.globalsolution.globalsolutionjava.modules.sensor.dtos.SensorDataCreateDTO;
import br.com.globalsolution.globalsolutionjava.modules.sensor.dtos.SensorDataResponseDTO;
import br.com.globalsolution.globalsolutionjava.modules.sensor.services.SensorDataService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sensor-data")
public class SensorDataController {

    @Autowired
    private SensorDataService sensorDataService;

    @PostMapping
    public ResponseEntity<SensorDataResponseDTO> create(@RequestBody @Valid SensorDataCreateDTO createDTO) {
        SensorDataResponseDTO response = sensorDataService.createSensorData(createDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}