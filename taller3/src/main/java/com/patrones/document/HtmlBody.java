package com.patrones.document;

/**
 * Concrete product: HTML body.
 */
public class HtmlBody implements Body {

    @Override
    public void render() {
        System.out.println("[HTML] Cuerpo - <main> con contenido principal del informe</main>");
    }
}
