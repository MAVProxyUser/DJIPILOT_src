package org.dom4j.tree;

import java.io.IOException;
import java.io.Serializable;
import java.io.Writer;
import java.util.List;
import org.dom4j.Document;
import org.dom4j.DocumentFactory;
import org.dom4j.Element;
import org.dom4j.Node;
import org.dom4j.NodeFilter;
import org.dom4j.XPath;
import org.dom4j.rule.Pattern;

public abstract class AbstractNode implements Serializable, Cloneable, Node {
    private static final DocumentFactory DOCUMENT_FACTORY;
    protected static final String[] NODE_TYPE_NAMES;

    static {
    }

    @Override  // org.dom4j.Node
    public Node asXPathResult(Element element0) {
    }

    @Override  // org.dom4j.Node
    public Object clone() {
    }

    public Pattern createPattern(String s) {
        return this.getDocumentFactory().createPattern(s);
    }

    @Override  // org.dom4j.Node
    public XPath createXPath(String s) {
    }

    public NodeFilter createXPathFilter(String s) {
    }

    protected Node createXPathResult(Element element0) {
    }

    @Override  // org.dom4j.Node
    public Node detach() {
    }

    @Override  // org.dom4j.Node
    public Document getDocument() {
    }

    protected DocumentFactory getDocumentFactory() {
    }

    @Override  // org.dom4j.Node
    public String getName() {
    }

    @Override  // org.dom4j.Node
    public short getNodeType() {
    }

    @Override  // org.dom4j.Node
    public String getNodeTypeName() {
    }

    @Override  // org.dom4j.Node
    public Element getParent() {
    }

    @Override  // org.dom4j.Node
    public String getPath() {
        return this.getPath(null);
    }

    @Override  // org.dom4j.Node
    public String getStringValue() {
        return this.getText();
    }

    @Override  // org.dom4j.Node
    public String getText() {
    }

    @Override  // org.dom4j.Node
    public String getUniquePath() {
    }

    @Override  // org.dom4j.Node
    public boolean hasContent() {
    }

    @Override  // org.dom4j.Node
    public boolean isReadOnly() {
    }

    @Override  // org.dom4j.Node
    public boolean matches(String s) {
        return this.createXPathFilter(s).matches(this);
    }

    @Override  // org.dom4j.Node
    public Number numberValueOf(String s) {
    }

    @Override  // org.dom4j.Node
    public List selectNodes(String s) {
    }

    @Override  // org.dom4j.Node
    public List selectNodes(String s, String s1) {
    }

    @Override  // org.dom4j.Node
    public List selectNodes(String s, String s1, boolean z) {
    }

    @Override  // org.dom4j.Node
    public Object selectObject(String s) {
    }

    @Override  // org.dom4j.Node
    public Node selectSingleNode(String s) {
    }

    @Override  // org.dom4j.Node
    public void setDocument(Document document0) {
    }

    @Override  // org.dom4j.Node
    public void setName(String s) {
    }

    @Override  // org.dom4j.Node
    public void setParent(Element element0) {
    }

    @Override  // org.dom4j.Node
    public void setText(String s) {
    }

    @Override  // org.dom4j.Node
    public boolean supportsParent() {
        return false;
    }

    @Override  // org.dom4j.Node
    public String valueOf(String s) {
    }

    @Override  // org.dom4j.Node
    public void write(Writer writer0) throws IOException {
    }
}

