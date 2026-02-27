package com.patrones.document;

/**
 * Client: uses a DocumentFactory (injected via constructor) to create and render
 * report components (Header, Body, Footer).
 */
public class ReportGenerator {

    private final DocumentFactory documentFactory;

    /**
     * Constructor with dependency injection of the document factory.
     *
     * @param documentFactory the factory that creates document components
     */
    public ReportGenerator(DocumentFactory documentFactory) {
        this.documentFactory = documentFactory;
    }

    /**
     * Creates and displays all report components (header, body, footer).
     */
    public void renderReport() {
        Header header = documentFactory.createHeader();
        Body body = documentFactory.createBody();
        Footer footer = documentFactory.createFooter();

        header.render();
        body.render();
        footer.render();
    }
}
