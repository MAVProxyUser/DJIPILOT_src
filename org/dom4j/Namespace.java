package org.dom4j;

import org.dom4j.tree.AbstractNode;
import org.dom4j.tree.NamespaceCache;

public class Namespace extends AbstractNode {
    protected static final NamespaceCache CACHE;
    public static final Namespace NO_NAMESPACE;
    public static final Namespace XML_NAMESPACE;
    private int hashCode;
    private String prefix;
    private String uri;

    static {
    }

    public Namespace(String s, String s1) {
    }

    @Override  // org.dom4j.Node
    public void accept(Visitor visitor0) {
    }

    @Override  // org.dom4j.Node
    public String asXML() {
        StringBuffer stringBuffer0 = new StringBuffer(10);
        String s = this.getPrefix();
        if(s != null && s.length() > 0) {
            stringBuffer0.append("xmlns:");
            stringBuffer0.append(s);
            stringBuffer0.append("=\"");
        }
        else {
            stringBuffer0.append("xmlns=\"");
        }
        stringBuffer0.append(this.getURI());
        stringBuffer0.append("\"");
        return stringBuffer0.toString();
    }

    protected int createHashCode() {
    }

    @Override  // org.dom4j.tree.AbstractNode
    public Node createXPathResult(Element element0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public static Namespace get(String s) {
    }

    public static Namespace get(String s, String s1) {
    }

    @Override  // org.dom4j.tree.AbstractNode
    public short getNodeType() {
    }

    @Override  // org.dom4j.Node
    public String getPath(Element element0) {
    }

    public String getPrefix() {
    }

    @Override  // org.dom4j.tree.AbstractNode
    public String getStringValue() {
    }

    @Override  // org.dom4j.tree.AbstractNode
    public String getText() {
    }

    public String getURI() {
    }

    @Override  // org.dom4j.Node
    public String getUniquePath(Element element0) {
    }

    public String getXPathNameStep() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

