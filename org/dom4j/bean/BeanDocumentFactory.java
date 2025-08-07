package org.dom4j.bean;

import org.dom4j.Attribute;
import org.dom4j.DocumentFactory;
import org.dom4j.Element;
import org.dom4j.QName;
import org.dom4j.tree.DefaultAttribute;
import org.xml.sax.Attributes;

public class BeanDocumentFactory extends DocumentFactory {
    private static BeanDocumentFactory singleton;

    static {
    }

    @Override  // org.dom4j.DocumentFactory
    public Attribute createAttribute(Element element0, QName qName0, String s) {
        return new DefaultAttribute(qName0, s);
    }

    protected Object createBean(QName qName0) {
    }

    protected Object createBean(QName qName0, Attributes attributes0) {
    }

    @Override  // org.dom4j.DocumentFactory
    public Element createElement(QName qName0) {
    }

    public Element createElement(QName qName0, Attributes attributes0) {
        Object object0 = this.createBean(qName0, attributes0);
        return object0 == null ? new BeanElement(qName0) : new BeanElement(qName0, object0);
    }

    @Override  // org.dom4j.DocumentFactory
    public static DocumentFactory getInstance() {
        return BeanDocumentFactory.singleton;
    }

    protected void handleException(Exception exception0) {
    }
}

