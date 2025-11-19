package br.com.globalsolution.globalsolutionjava.modules.report.services;

import br.com.globalsolution.globalsolutionjava.modules.checkin.entities.EmployeeCheckin;
import br.com.globalsolution.globalsolutionjava.modules.checkin.enums.StressLevel;
import br.com.globalsolution.globalsolutionjava.modules.checkin.repositories.EmployeeCheckinRepository;
import br.com.globalsolution.globalsolutionjava.modules.report.dtos.ReportAlertDTO;
import br.com.globalsolution.globalsolutionjava.modules.sensor.entities.SensorData;
import br.com.globalsolution.globalsolutionjava.modules.sensor.enums.SensorType;
import br.com.globalsolution.globalsolutionjava.modules.sensor.repositories.SensorDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReportService {

    @Autowired
    private EmployeeCheckinRepository checkinRepository;

    @Autowired
    private SensorDataRepository sensorDataRepository;

    public ReportAlertDTO getSimpleReport() {
        
        LocalDateTime oneHourAgo = LocalDateTime.now().minusHours(1);

        List<EmployeeCheckin> highStressCheckins = checkinRepository.findAll().stream()
                .filter(c -> c.getTimestamp().isAfter(oneHourAgo) && c.getStress() == StressLevel.ALTO)
                .toList();

        List<SensorData> highNoiseData = sensorDataRepository.findAll().stream()
                .filter(s -> s.getTimestamp().isAfter(oneHourAgo) &&
                             s.getType() == SensorType.RUIDO_DB &&
                             s.getValue() > 80)
                .toList();

        if (highStressCheckins.size() > 2 && highNoiseData.size() > 2) {
            return new ReportAlertDTO(
                    "Alerta de Ruído Elevado",
                    "Níveis de ruído na 'Ala B' estão altos (>80dB), coincidindo com 3+ relatos de estresse alto. Verifique o ambiente da 'Ala B'.",
                    "Correlation: " + highStressCheckins.size() + " stress reports + " + highNoiseData.size() + " noise events."
            );
        }

        return new ReportAlertDTO(
                "Ambiente Estável",
                "Nenhum alerta crítico detectado na última hora.",
                "N/A"
        );
    }
}