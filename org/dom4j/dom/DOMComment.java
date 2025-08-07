package org.dom4j.dom;

import org.dom4j.Element;
import org.dom4j.tree.DefaultComment;
import org.w3c.dom.Comment;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.UserDataHandler;

public class DOMComment extends DefaultComment implements Comment {
    public DOMComment(String s) {
    }

    public DOMComment(Element element0, String s) {
    }

    @Override  // org.w3c.dom.Node
    public Node appendChild(Node node0) throws DOMException {
    }

    @Override  // org.w3c.dom.CharacterData
    public void appendData(String s) throws DOMException {
    }

    private void checkNewChildNode(Node node0) throws DOMException {
    }

    @Override  // org.w3c.dom.Node
    public Node cloneNode(boolean z) {
    }

    @Override  // org.w3c.dom.Node
    public short compareDocumentPosition(Node node0) throws DOMException {
    }

    @Override  // org.w3c.dom.CharacterData
    public void deleteData(int v, int v1) throws DOMException {
    }

    @Override  // org.w3c.dom.Node
    public NamedNodeMap getAttributes() {
    }

    @Override  // org.w3c.dom.Node
    public String getBaseURI() {
        DOMNodeHelper.notSupported();
        return null;
    }

    @Override  // org.w3c.dom.Node
    public NodeList getChildNodes() {
    }

    @Override  // org.w3c.dom.CharacterData
    public String getData() throws DOMException {
        return DOMNodeHelper.getData(this);
    }

    @Override  // org.w3c.dom.Node
    public Object getFeature(String s, String s1) {
        DOMNodeHelper.notSupported();
        return null;
    }

    @Override  // org.w3c.dom.Node
    public Node getFirstChild() {
    }

    @Override  // org.w3c.dom.Node
    public Node getLastChild() {
    }

    @Override  // org.w3c.dom.CharacterData
    public int getLength() {
        return DOMNodeHelper.getLength(this);
    }

    @Override  // org.w3c.dom.Node
    public String getLocalName() {
    }

    @Override  // org.w3c.dom.Node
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

    @Override  // org.w3c.dom.Node
    public Node getParentNode() {
    }

    @Override  // org.w3c.dom.Node
    public String getPrefix() {
    }

    @Override  // org.w3c.dom.Node
    public Node getPreviousSibling() {
        return DOMNodeHelper.getPreviousSibling(this);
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
    }

    @Override  // org.w3c.dom.Node
    public Node insertBefore(Node node0, Node node1) throws DOMException {
    }

    @Override  // org.w3c.dom.CharacterData
    public void insertData(int v, String s) throws DOMException {
    }

    @Override  // org.w3c.dom.Node
    public boolean isDefaultNamespace(String s) {
    }

    @Override  // org.w3c.dom.Node
    public boolean isEqualNode(Node node0) {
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

    @Override  // org.w3c.dom.CharacterData
    public void replaceData(int v, int v1, String s) throws DOMException {
    }

    @Override  // org.w3c.dom.CharacterData
    public void setData(String s) throws DOMException {
        DOMNodeHelper.setData(this, s);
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

    @Override  // org.w3c.dom.CharacterData
    public String substringData(int v, int v1) throws DOMException {
    }

    public boolean supports(String s, String s1) {
    }
}

