package com.patrones.document;

/**
 * Abstract factory: creates families of document components (Header, Body, Footer).
 */
public interface DocumentFactory {

    /**
     * Creates the header component for this document format.
     *
     * @return a Header instance
     */
    Header createHeader();

    /**
     * Creates the body component for this document format.
     *
     * @return a Body instance
     */
    Body createBody();

    /**
     * Creates the footer component for this document format.
     *
     * @return a Footer instance
     */
    Footer createFooter();
}
