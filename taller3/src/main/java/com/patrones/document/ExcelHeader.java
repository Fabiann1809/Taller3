package com.patrones.document;

/**
 * Concrete product: Excel header.
 */
public class ExcelHeader implements Header {

    @Override
    public void render() {
        System.out.println("[Excel] Encabezado de hoja - Fila de títulos de columnas");
    }
}
