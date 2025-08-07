package org.dom4j.tree;

import org.dom4j.Element;
import org.dom4j.Node;

public class FlyweightEntity extends AbstractEntity {
    protected String name;
    protected String text;

    protected FlyweightEntity() {
    }

    public FlyweightEntity(String s) {
    }

    public FlyweightEntity(String s, String s1) {
    }

    @Override  // org.dom4j.tree.AbstractNode
    protected Node createXPathResult(Element element0) {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public String getName() {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public String getText() {
        return this.text;
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public void setText(String s) {
        if(this.text != null) {
            this.text = s;
            return;
        }
        throw new UnsupportedOperationException("This Entity is read-only. It cannot be modified");
    }
}

