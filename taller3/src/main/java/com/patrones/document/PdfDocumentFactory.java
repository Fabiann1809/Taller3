package com.patrones.document;

/**
 * Concrete factory: creates PDF document components.
 */
public class PdfDocumentFactory implements DocumentFactory {

    @Override
    public Header createHeader() {
        return new PdfHeader();
    }

    @Override
    public Body createBody() {
        return new PdfBody();
    }

    @Override
    public Footer createFooter() {
        return new PdfFooter();
    }
}
