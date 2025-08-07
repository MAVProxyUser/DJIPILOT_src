package org.dom4j.tree;

import org.dom4j.Namespace;
import org.dom4j.QName;

public class FlyweightAttribute extends AbstractAttribute {
    private QName qname;
    protected String value;

    public FlyweightAttribute(String s, String s1) {
    }

    public FlyweightAttribute(String s, String s1, Namespace namespace0) {
    }

    public FlyweightAttribute(QName qName0) {
    }

    public FlyweightAttribute(QName qName0, String s) {
    }

    @Override  // org.dom4j.Attribute
    public QName getQName() {
    }

    @Override  // org.dom4j.Attribute
    public String getValue() {
    }
}

