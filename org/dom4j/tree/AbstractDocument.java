package org.dom4j.tree;

import java.io.IOException;
import java.io.Writer;
import java.util.Map;
import org.dom4j.Document;
import org.dom4j.Element;
import org.dom4j.Node;
import org.dom4j.QName;
import org.dom4j.Visitor;

public abstract class AbstractDocument extends AbstractBranch implements Document {
    protected String encoding;

    @Override  // org.dom4j.Node
    public void accept(Visitor visitor0) {
    }

    @Override  // org.dom4j.tree.AbstractBranch, org.dom4j.Branch
    public void add(Element element0) {
    }

    @Override  // org.dom4j.Document
    public Document addComment(String s) {
    }

    @Override  // org.dom4j.tree.AbstractBranch, org.dom4j.Branch
    public Element addElement(String s) {
    }

    @Override  // org.dom4j.tree.AbstractBranch, org.dom4j.Branch
    public Element addElement(String s, String s1) {
    }

    @Override  // org.dom4j.tree.AbstractBranch, org.dom4j.Branch
    public Element addElement(QName qName0) {
    }

    @Override  // org.dom4j.Document
    public Document addProcessingInstruction(String s, String s1) {
    }

    @Override  // org.dom4j.Document
    public Document addProcessingInstruction(String s, Map map0) {
    }

    @Override  // org.dom4j.Node
    public String asXML() {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public Node asXPathResult(Element element0) {
    }

    protected void checkAddElementAllowed(Element element0) {
    }

    @Override  // org.dom4j.tree.AbstractBranch
    protected void childAdded(Node node0) {
    }

    @Override  // org.dom4j.tree.AbstractBranch
    protected void childRemoved(Node node0) {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public Document getDocument() {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public short getNodeType() {
    }

    @Override  // org.dom4j.Node
    public String getPath(Element element0) {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public String getStringValue() {
        Element element0 = this.getRootElement();
        return element0 == null ? "" : element0.getStringValue();
    }

    @Override  // org.dom4j.Node
    public String getUniquePath(Element element0) {
    }

    @Override  // org.dom4j.Document
    public String getXMLEncoding() {
    }

    @Override  // org.dom4j.Branch
    public void normalize() {
    }

    @Override  // org.dom4j.tree.AbstractBranch, org.dom4j.Branch
    public boolean remove(Element element0) {
        boolean z = super.remove(element0);
        if(this.getRootElement() != null && (z)) {
            this.setRootElement(null);
        }
        element0.setDocument(null);
        return z;
    }

    protected abstract void rootElementAdded(Element arg1);

    @Override  // org.dom4j.Document
    public void setRootElement(Element element0) {
    }

    @Override  // org.dom4j.Document
    public void setXMLEncoding(String s) {
    }

    @Override
    public String toString() {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public void write(Writer writer0) throws IOException {
    }
}

