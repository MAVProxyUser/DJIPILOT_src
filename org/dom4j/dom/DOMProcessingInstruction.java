package org.dom4j.dom;

import java.util.Map;
import org.dom4j.Element;
import org.dom4j.tree.DefaultProcessingInstruction;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.ProcessingInstruction;
import org.w3c.dom.UserDataHandler;

public class DOMProcessingInstruction extends DefaultProcessingInstruction implements ProcessingInstruction {
    public DOMProcessingInstruction(String s, String s1) {
    }

    public DOMProcessingInstruction(String s, Map map0) {
    }

    public DOMProcessingInstruction(Element element0, String s, String s1) {
    }

    @Override  // org.w3c.dom.Node
    public Node appendChild(Node node0) throws DOMException {
    }

    private void checkNewChildNode(Node node0) throws DOMException {
    }

    @Override  // org.w3c.dom.Node
    public Node cloneNode(boolean z) {
        return DOMNodeHelper.cloneNode(this, z);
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

    @Override  // org.w3c.dom.ProcessingInstruction
    public String getData() {
        return this.getText();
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
        return DOMNodeHelper.getNodeValue(this);
    }

    @Override  // org.w3c.dom.Node
    public Document getOwnerDocument() {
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
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override  // org.w3c.dom.Node
    public boolean hasAttributes() {
    }

    @Override  // org.w3c.dom.Node
    public boolean hasChildNodes() {
    }

    @Override  // org.w3c.dom.Node
    public Node insertBefore(Node node0, Node node1) throws DOMException {
        this.checkNewChildNode(node0);
        return DOMNodeHelper.insertBefore(this, node0, node1);
    }

    @Override  // org.w3c.dom.Node
    public boolean isDefaultNamespace(String s) {
    }

    @Override  // org.w3c.dom.Node
    public boolean isEqualNode(Node node0) {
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
        DOMNodeHelper.notSupported();
        return null;
    }

    @Override  // org.w3c.dom.Node
    public void normalize() {
    }

    @Override  // org.w3c.dom.Node
    public Node removeChild(Node node0) throws DOMException {
        return DOMNodeHelper.removeChild(this, node0);
    }

    @Override  // org.w3c.dom.Node
    public Node replaceChild(Node node0, Node node1) throws DOMException {
        this.checkNewChildNode(node0);
        return DOMNodeHelper.replaceChild(this, node0, node1);
    }

    @Override  // org.w3c.dom.ProcessingInstruction
    public void setData(String s) throws DOMException {
        if(!this.isReadOnly()) {
            this.setText(s);
            return;
        }
        throw new DOMException(7, "This ProcessingInstruction is read only");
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

