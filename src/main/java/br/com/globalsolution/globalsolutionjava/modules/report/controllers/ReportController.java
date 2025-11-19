package br.com.globalsolution.globalsolutionjava.modules.report.controllers;

import br.com.globalsolution.globalsolutionjava.modules.report.dtos.ReportAlertDTO;
import br.com.globalsolution.globalsolutionjava.modules.report.services.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @GetMapping("/simple-alert")
    public ResponseEntity<ReportAlertDTO> getSimpleAlertReport() {
        ReportAlertDTO report = reportService.getSimpleReport();
        return ResponseEntity.ok(report);
    }
}