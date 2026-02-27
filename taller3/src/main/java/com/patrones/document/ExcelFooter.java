package com.patrones.document;

/**
 * Concrete product: Excel footer.
 */
public class ExcelFooter implements Footer {

    @Override
    public void render() {
        System.out.println("[Excel] Pie de hoja - Resumen y totales");
    }
}
