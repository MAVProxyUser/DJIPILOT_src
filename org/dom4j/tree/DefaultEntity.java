package org.dom4j.tree;

import org.dom4j.Element;

public class DefaultEntity extends FlyweightEntity {
    private Element parent;

    public DefaultEntity(String s) {
    }

    public DefaultEntity(String s, String s1) {
    }

    public DefaultEntity(Element element0, String s, String s1) {
        super(s, s1);
        this.parent = element0;
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public Element getParent() {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public boolean isReadOnly() {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public void setName(String s) {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public void setParent(Element element0) {
    }

    @Override  // org.dom4j.tree.FlyweightEntity
    public void setText(String s) {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public boolean supportsParent() {
        return true;
    }
}

