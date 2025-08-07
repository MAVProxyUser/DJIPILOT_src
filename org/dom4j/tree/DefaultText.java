package org.dom4j.tree;

import org.dom4j.Element;

public class DefaultText extends FlyweightText {
    private Element parent;

    public DefaultText(String s) {
    }

    public DefaultText(Element element0, String s) {
        super(s);
        this.parent = element0;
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

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public void setText(String s) {
        this.text = s;
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public boolean supportsParent() {
    }
}

