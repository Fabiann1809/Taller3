package com.patrones.document;

/**
 * Concrete product: HTML footer.
 */
public class HtmlFooter implements Footer {

    @Override
    public void render() {
        System.out.println("[HTML] Pie de página - <footer> con información final</footer>");
    }
}
