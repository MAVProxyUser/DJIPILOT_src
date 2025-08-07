package org.dom4j.tree;

import java.io.IOException;
import java.io.Writer;
import org.dom4j.Attribute;
import org.dom4j.Element;
import org.dom4j.Namespace;
import org.dom4j.Node;
import org.dom4j.Visitor;

public abstract class AbstractAttribute extends AbstractNode implements Attribute {
    @Override  // org.dom4j.Node
    public void accept(Visitor visitor0) {
    }

    @Override  // org.dom4j.Node
    public String asXML() {
    }

    @Override  // org.dom4j.tree.AbstractNode
    protected Node createXPathResult(Element element0) {
    }

    @Override  // org.dom4j.Attribute
    public Object getData() {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public String getName() {
    }

    @Override  // org.dom4j.Attribute
    public Namespace getNamespace() {
    }

    @Override  // org.dom4j.Attribute
    public String getNamespacePrefix() {
    }

    @Override  // org.dom4j.Attribute
    public String getNamespaceURI() {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public short getNodeType() {
    }

    @Override  // org.dom4j.Node
    public String getPath(Element element0) {
    }

    @Override  // org.dom4j.Attribute
    public String getQualifiedName() {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public String getText() {
        return this.getValue();
    }

    @Override  // org.dom4j.Node
    public String getUniquePath(Element element0) {
    }

    @Override  // org.dom4j.Attribute
    public void setData(Object object0) {
        this.setValue((object0 == null ? null : object0.toString()));
    }

    @Override  // org.dom4j.Attribute
    public void setNamespace(Namespace namespace0) {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public void setText(String s) {
        this.setValue(s);
    }

    @Override  // org.dom4j.Attribute
    public void setValue(String s) {
    }

    @Override
    public String toString() {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public void write(Writer writer0) throws IOException {
    }
}

