package com.patrones.document;

/**
 * Concrete factory: creates Excel document components.
 */
public class ExcelDocumentFactory implements DocumentFactory {

    @Override
    public Header createHeader() {
        return new ExcelHeader();
    }

    @Override
    public Body createBody() {
        return new ExcelBody();
    }

    @Override
    public Footer createFooter() {
        return new ExcelFooter();
    }
}
