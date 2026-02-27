package com.patrones.document;

/**
 * Concrete product: PDF header.
 */
public class PdfHeader implements Header {

    @Override
    public void render() {
        System.out.println("[PDF] Encabezado del documento - Título del informe");
    }
}
