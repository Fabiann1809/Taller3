package com.patrones.document;

/**
 * Concrete product: PDF footer.
 */
public class PdfFooter implements Footer {

    @Override
    public void render() {
        System.out.println("[PDF] Pie de página - Página 1 de N");
    }
}
