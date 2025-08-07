package org.dom4j.tree;

import org.dom4j.Comment;
import org.dom4j.Element;
import org.dom4j.Node;

public class FlyweightComment extends AbstractComment implements Comment {
    protected String text;

    public FlyweightComment(String s) {
    }

    @Override  // org.dom4j.tree.AbstractNode
    protected Node createXPathResult(Element element0) {
        return new DefaultComment(element0, this.getText());
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public String getText() {
    }
}

