package org.dom4j.dom;

import org.dom4j.Element;
import org.dom4j.QName;
import org.dom4j.tree.DefaultAttribute;
import org.w3c.dom.Attr;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.TypeInfo;
import org.w3c.dom.UserDataHandler;

public class DOMAttribute extends DefaultAttribute implements Attr {
    public DOMAttribute(Element element0, QName qName0, String s) {
        super(element0, qName0, s);
    }

    public DOMAttribute(QName qName0) {
    }

    public DOMAttribute(QName qName0, String s) {
    }

    @Override  // org.w3c.dom.Node
    public Node appendChild(Node node0) throws DOMException {
        this.checkNewChildNode(node0);
        return DOMNodeHelper.appendChild(this, node0);
    }

    private void checkNewChildNode(Node node0) throws DOMException {
    }

    @Override  // org.w3c.dom.Node
    public Node cloneNode(boolean z) {
    }

    @Override  // org.w3c.dom.Node
    public short compareDocumentPosition(Node node0) throws DOMException {
        DOMNodeHelper.notSupported();
        return 0;
    }

    @Override  // org.w3c.dom.Node
    public NamedNodeMap getAttributes() {
    }

    @Override  // org.w3c.dom.Node
    public String getBaseURI() {
    }

    @Override  // org.w3c.dom.Node
    public NodeList getChildNodes() {
    }

    @Override  // org.w3c.dom.Node
    public Object getFeature(String s, String s1) {
    }

    @Override  // org.w3c.dom.Node
    public Node getFirstChild() {
    }

    @Override  // org.w3c.dom.Node
    public Node getLastChild() {
    }

    @Override  // org.w3c.dom.Node
    public String getLocalName() {
    }

    @Override  // org.w3c.dom.Node, org.dom4j.tree.AbstractAttribute
    public String getNamespaceURI() {
    }

    @Override  // org.w3c.dom.Node
    public Node getNextSibling() {
    }

    @Override  // org.w3c.dom.Node
    public String getNodeName() {
    }

    @Override  // org.w3c.dom.Node
    public String getNodeValue() throws DOMException {
    }

    @Override  // org.w3c.dom.Node
    public Document getOwnerDocument() {
        return DOMNodeHelper.getOwnerDocument(this);
    }

    @Override  // org.w3c.dom.Attr
    public org.w3c.dom.Element getOwnerElement() {
    }

    @Override  // org.w3c.dom.Node
    public Node getParentNode() {
    }

    @Override  // org.w3c.dom.Node
    public String getPrefix() {
    }

    @Override  // org.w3c.dom.Node
    public Node getPreviousSibling() {
    }

    @Override  // org.w3c.dom.Attr
    public TypeInfo getSchemaTypeInfo() {
    }

    @Override  // org.w3c.dom.Attr
    public boolean getSpecified() {
    }

    @Override  // org.w3c.dom.Node
    public String getTextContent() throws DOMException {
    }

    @Override  // org.w3c.dom.Node
    public Object getUserData(String s) {
    }

    @Override  // org.w3c.dom.Node
    public boolean hasAttributes() {
        return DOMNodeHelper.hasAttributes(this);
    }

    @Override  // org.w3c.dom.Node
    public boolean hasChildNodes() {
        return false;
    }

    @Override  // org.w3c.dom.Node
    public Node insertBefore(Node node0, Node node1) throws DOMException {
        this.checkNewChildNode(node0);
        return DOMNodeHelper.insertBefore(this, node0, node1);
    }

    @Override  // org.w3c.dom.Node
    public boolean isDefaultNamespace(String s) {
        DOMNodeHelper.notSupported();
        return false;
    }

    @Override  // org.w3c.dom.Node
    public boolean isEqualNode(Node node0) {
    }

    @Override  // org.w3c.dom.Attr
    public boolean isId() {
        DOMNodeHelper.notSupported();
        return false;
    }

    @Override  // org.w3c.dom.Node
    public boolean isSameNode(Node node0) {
    }

    @Override  // org.w3c.dom.Node
    public boolean isSupported(String s, String s1) {
    }

    @Override  // org.w3c.dom.Node
    public String lookupNamespaceURI(String s) {
    }

    @Override  // org.w3c.dom.Node
    public String lookupPrefix(String s) {
    }

    @Override  // org.w3c.dom.Node
    public void normalize() {
    }

    @Override  // org.w3c.dom.Node
    public Node removeChild(Node node0) throws DOMException {
    }

    @Override  // org.w3c.dom.Node
    public Node replaceChild(Node node0, Node node1) throws DOMException {
    }

    @Override  // org.w3c.dom.Node
    public void setNodeValue(String s) throws DOMException {
    }

    @Override  // org.w3c.dom.Node
    public void setPrefix(String s) throws DOMException {
    }

    @Override  // org.w3c.dom.Node
    public void setTextContent(String s) throws DOMException {
    }

    @Override  // org.w3c.dom.Node
    public Object setUserData(String s, Object object0, UserDataHandler userDataHandler0) {
    }

    public boolean supports(String s, String s1) {
    }
}

