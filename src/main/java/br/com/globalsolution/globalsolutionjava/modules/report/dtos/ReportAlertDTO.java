package br.com.globalsolution.globalsolutionjava.modules.report.dtos;

public record ReportAlertDTO(
        String alertTitle,
        String suggestedAction,
        String correlationData
) {
}