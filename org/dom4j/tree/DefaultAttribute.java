package org.dom4j.tree;

import org.dom4j.Element;
import org.dom4j.Namespace;
import org.dom4j.QName;

public class DefaultAttribute extends FlyweightAttribute {
    private Element parent;

    public DefaultAttribute(String s, String s1) {
    }

    public DefaultAttribute(String s, String s1, Namespace namespace0) {
    }

    public DefaultAttribute(Element element0, String s, String s1, Namespace namespace0) {
        super(s, s1, namespace0);
        this.parent = element0;
    }

    public DefaultAttribute(Element element0, QName qName0, String s) {
        super(qName0, s);
        this.parent = element0;
    }

    public DefaultAttribute(QName qName0) {
    }

    public DefaultAttribute(QName qName0, String s) {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public Element getParent() {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public boolean isReadOnly() {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public void setParent(Element element0) {
    }

    @Override  // org.dom4j.tree.AbstractAttribute
    public void setValue(String s) {
        this.value = s;
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public boolean supportsParent() {
    }
}

