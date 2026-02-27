package com.patrones.document;

/**
 * Concrete product: PDF body.
 */
public class PdfBody implements Body {

    @Override
    public void render() {
        System.out.println("[PDF] Cuerpo del documento - Contenido principal del informe");
    }
}
