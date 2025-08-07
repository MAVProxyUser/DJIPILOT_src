package org.dom4j.util;

import org.dom4j.Attribute;
import org.dom4j.DocumentFactory;
import org.dom4j.Element;
import org.dom4j.QName;

public class UserDataDocumentFactory extends DocumentFactory {
    protected static transient UserDataDocumentFactory singleton;

    static {
    }

    @Override  // org.dom4j.DocumentFactory
    public Attribute createAttribute(Element element0, QName qName0, String s) {
    }

    @Override  // org.dom4j.DocumentFactory
    public Element createElement(QName qName0) {
    }

    @Override  // org.dom4j.DocumentFactory
    public static DocumentFactory getInstance() {
    }
}

