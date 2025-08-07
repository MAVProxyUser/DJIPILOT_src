package org.dom4j.tree;

import org.dom4j.Element;
import org.dom4j.Node;
import org.dom4j.Text;

public class FlyweightText extends AbstractText implements Text {
    protected String text;

    public FlyweightText(String s) {
    }

    @Override  // org.dom4j.tree.AbstractNode
    protected Node createXPathResult(Element element0) {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public String getText() {
    }
}

