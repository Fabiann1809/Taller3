package com.patrones;

import com.patrones.document.DocumentFactory;
import com.patrones.document.ExcelDocumentFactory;
import com.patrones.document.HtmlDocumentFactory;
import com.patrones.document.PdfDocumentFactory;
import com.patrones.document.ReportGenerator;

import java.util.Scanner;

/**
 * Demo class to test the Document Generation system (Abstract Factory Pattern).
 * User selects format (PDF, Excel, HTML) and the report is generated.
 */
public class Main {

    private static final String FORMAT_PDF = "1";
    private static final String FORMAT_EXCEL = "2";
    private static final String FORMAT_HTML = "3";

    public static void main(String[] args) {
        DocumentFactory factory = selectDocumentFactory();
        if (factory == null) {
            System.out.println("Formato no válido. Saliendo.");
            return;
        }

        ReportGenerator reportGenerator = new ReportGenerator(factory);
        System.out.println("\n--- Informe generado ---");
        reportGenerator.renderReport();
        System.out.println("--- Fin del informe ---\n");
    }

    private static DocumentFactory selectDocumentFactory() {
        System.out.println("Sistema de generación de documentos");
        System.out.println("Seleccione el formato del informe:");
        System.out.println("  1 - PDF");
        System.out.println("  2 - Excel");
        System.out.println("  3 - HTML");
        System.out.print("Opción: ");

        try (Scanner scanner = new Scanner(System.in)) {
            String option = scanner.nextLine().trim();

            switch (option) {
                case FORMAT_PDF:
                    return new PdfDocumentFactory();
                case FORMAT_EXCEL:
                    return new ExcelDocumentFactory();
                case FORMAT_HTML:
                    return new HtmlDocumentFactory();
                default:
                    return null;
            }
        }
    }
}
