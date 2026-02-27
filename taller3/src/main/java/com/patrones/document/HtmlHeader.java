package com.patrones.document;

/**
 * Concrete product: HTML header.
 */
public class HtmlHeader implements Header {

    @Override
    public void render() {
        System.out.println("[HTML] Encabezado - <header> con título del informe</header>");
    }
}
