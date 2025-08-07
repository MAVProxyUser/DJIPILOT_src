package org.dom4j.dom;

import org.w3c.dom.DOMException;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

public class DOMAttributeNodeMap implements NamedNodeMap {
    private DOMElement element;

    public DOMAttributeNodeMap(DOMElement dOMElement0) {
    }

    public void foo() throws DOMException {
    }

    @Override  // org.w3c.dom.NamedNodeMap
    public int getLength() {
    }

    @Override  // org.w3c.dom.NamedNodeMap
    public Node getNamedItem(String s) {
    }

    @Override  // org.w3c.dom.NamedNodeMap
    public Node getNamedItemNS(String s, String s1) {
    }

    @Override  // org.w3c.dom.NamedNodeMap
    public Node item(int v) {
        return DOMNodeHelper.asDOMAttr(this.element.attribute(v));
    }

    @Override  // org.w3c.dom.NamedNodeMap
    public Node removeNamedItem(String s) throws DOMException {
    }

    @Override  // org.w3c.dom.NamedNodeMap
    public Node removeNamedItemNS(String s, String s1) throws DOMException {
    }

    @Override  // org.w3c.dom.NamedNodeMap
    public Node setNamedItem(Node node0) throws DOMException {
    }

    @Override  // org.w3c.dom.NamedNodeMap
    public Node setNamedItemNS(Node node0) throws DOMException {
    }
}

