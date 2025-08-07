package org.dom4j.tree;

import java.io.IOException;
import java.io.Writer;
import org.dom4j.Element;
import org.dom4j.Entity;
import org.dom4j.Visitor;

public abstract class AbstractEntity extends AbstractNode implements Entity {
    @Override  // org.dom4j.Node
    public void accept(Visitor visitor0) {
    }

    @Override  // org.dom4j.Node
    public String asXML() {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public short getNodeType() {
        return 5;
    }

    @Override  // org.dom4j.Node
    public String getPath(Element element0) {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public String getStringValue() {
    }

    @Override  // org.dom4j.Node
    public String getUniquePath(Element element0) {
        Element element1 = this.getParent();
        return element1 == null || element1 == element0 ? "text()" : element1.getUniquePath(element0) + "/text()";
    }

    @Override
    public String toString() {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public void write(Writer writer0) throws IOException {
    }
}

