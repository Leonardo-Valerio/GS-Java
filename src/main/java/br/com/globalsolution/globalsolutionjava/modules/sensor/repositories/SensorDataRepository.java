package br.com.globalsolution.globalsolutionjava.modules.sensor.repositories;

import br.com.globalsolution.globalsolutionjava.modules.sensor.entities.SensorData;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SensorDataRepository extends JpaRepository<SensorData, UUID> {
}