package com.patrones.document;

/**
 * Concrete factory: creates HTML document components.
 */
public class HtmlDocumentFactory implements DocumentFactory {

    @Override
    public Header createHeader() {
        return new HtmlHeader();
    }

    @Override
    public Body createBody() {
        return new HtmlBody();
    }

    @Override
    public Footer createFooter() {
        return new HtmlFooter();
    }
}
