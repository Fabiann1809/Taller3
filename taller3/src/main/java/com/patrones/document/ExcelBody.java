package com.patrones.document;

/**
 * Concrete product: Excel body.
 */
public class ExcelBody implements Body {

    @Override
    public void render() {
        System.out.println("[Excel] Cuerpo de hoja - Celdas con datos del informe");
    }
}
