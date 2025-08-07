package org.dom4j.io;

import org.dom4j.Element;
import org.dom4j.ElementHandler;

class PruningElementStack extends ElementStack {
    private ElementHandler elementHandler;
    private int matchingElementIndex;
    private String[] path;

    public PruningElementStack(String[] arr_s, ElementHandler elementHandler0) {
    }

    public PruningElementStack(String[] arr_s, ElementHandler elementHandler0, int v) {
    }

    private void checkPath() {
    }

    protected void pathMatches(Element element0, Element element1) {
    }

    @Override  // org.dom4j.io.ElementStack
    public Element popElement() {
    }

    protected boolean validElement(Element element0, int v) {
    }
}

