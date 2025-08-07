package org.dom4j.util;

import org.dom4j.DocumentFactory;
import org.dom4j.Element;
import org.dom4j.QName;

public class IndexedDocumentFactory extends DocumentFactory {
    protected static transient IndexedDocumentFactory singleton;

    static {
    }

    @Override  // org.dom4j.DocumentFactory
    public Element createElement(QName qName0) {
        return new IndexedElement(qName0);
    }

    public Element createElement(QName qName0, int v) {
    }

    @Override  // org.dom4j.DocumentFactory
    public static DocumentFactory getInstance() {
    }
}

