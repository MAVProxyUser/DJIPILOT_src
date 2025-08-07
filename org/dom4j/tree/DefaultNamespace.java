package org.dom4j.tree;

import org.dom4j.Element;
import org.dom4j.Namespace;

public class DefaultNamespace extends Namespace {
    private Element parent;

    public DefaultNamespace(String s, String s1) {
        super(s, s1);
    }

    public DefaultNamespace(Element element0, String s, String s1) {
    }

    @Override  // org.dom4j.Namespace
    public int createHashCode() {
    }

    @Override  // org.dom4j.Namespace
    public boolean equals(Object object0) {
        return !(object0 instanceof DefaultNamespace) || ((DefaultNamespace)object0).parent != this.parent ? false : super.equals(object0);
    }

    @Override  // org.dom4j.tree.AbstractNode
    public Element getParent() {
    }

    @Override  // org.dom4j.Namespace
    public int hashCode() {
    }

    @Override  // org.dom4j.tree.AbstractNode
    public boolean isReadOnly() {
    }

    @Override  // org.dom4j.tree.AbstractNode
    public void setParent(Element element0) {
    }

    @Override  // org.dom4j.tree.AbstractNode
    public boolean supportsParent() {
    }
}

