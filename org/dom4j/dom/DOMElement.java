package org.dom4j.dom;

import org.dom4j.Attribute;
import org.dom4j.DocumentFactory;
import org.dom4j.Namespace;
import org.dom4j.QName;
import org.dom4j.tree.DefaultElement;
import org.w3c.dom.Attr;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.TypeInfo;
import org.w3c.dom.UserDataHandler;

public class DOMElement extends DefaultElement implements Element {
    private static final DocumentFactory DOCUMENT_FACTORY;

    static {
        DOMElement.DOCUMENT_FACTORY = DOMDocumentFactory.getInstance();
    }

    public DOMElement(String s) {
    }

    public DOMElement(String s, Namespace namespace0) {
    }

    public DOMElement(QName qName0) {
        super(qName0);
    }

    public DOMElement(QName qName0, int v) {
    }

    @Override  // org.w3c.dom.Node
    public Node appendChild(Node node0) throws DOMException {
        this.checkNewChildNode(node0);
        return DOMNodeHelper.appendChild(this, node0);
    }

    protected Attribute attribute(String s, String s1) {
        for(Object object0: this.attributeList()) {
            Attribute attribute0 = (Attribute)object0;
            if(!s1.equals(attribute0.getName()) || (s != null && s.length() != 0 || attribute0.getNamespaceURI() != null && attribute0.getNamespaceURI().length() != 0) && (s == null || !s.equals(attribute0.getNamespaceURI()))) {
                continue;
            }
            return attribute0;
        }
        return null;
    }

    protected Attribute attribute(Attr attr0) {
    }

    private void checkNewChildNode(Node node0) throws DOMException {
        switch(node0.getNodeType()) {
            case 1: 
            case 3: 
            case 4: 
            case 5: 
            case 7: 
            case 8: {
                return;
            }
            default: {
                throw new DOMException(3, "Given node cannot be a child of element");
            }
        }
    }

    @Override  // org.w3c.dom.Node
    public Node cloneNode(boolean z) {
        return DOMNodeHelper.cloneNode(this, z);
    }

    @Override  // org.w3c.dom.Node
    public short compareDocumentPosition(Node node0) throws DOMException {
    }

    protected Attribute createAttribute(Attr attr0) {
    }

    @Override  // org.w3c.dom.Element
    public String getAttribute(String s) {
    }

    @Override  // org.w3c.dom.Element
    public String getAttributeNS(String s, String s1) {
    }

    @Override  // org.w3c.dom.Element
    public Attr getAttributeNode(String s) {
    }

    @Override  // org.w3c.dom.Element
    public Attr getAttributeNodeNS(String s, String s1) {
    }

    @Override  // org.w3c.dom.Node
    public NamedNodeMap getAttributes() {
        return new DOMAttributeNodeMap(this);
    }

    @Override  // org.w3c.dom.Node
    public String getBaseURI() {
    }

    @Override  // org.w3c.dom.Node
    public NodeList getChildNodes() {
    }

    @Override  // org.dom4j.tree.DefaultElement
    public DocumentFactory getDocumentFactory() {
    }

    @Override  // org.w3c.dom.Element
    public NodeList getElementsByTagName(String s) {
    }

    @Override  // org.w3c.dom.Element
    public NodeList getElementsByTagNameNS(String s, String s1) {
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

    @Override  // org.dom4j.tree.AbstractElement, org.w3c.dom.Node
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
        return null;
    }

    @Override  // org.w3c.dom.Node
    public Document getOwnerDocument() {
    }

    @Override  // org.w3c.dom.Node
    public Node getParentNode() {
        return DOMNodeHelper.getParentNode(this);
    }

    @Override  // org.w3c.dom.Node
    public String getPrefix() {
    }

    @Override  // org.w3c.dom.Node
    public Node getPreviousSibling() {
    }

    protected QName getQName(String s, String s1) {
    }

    @Override  // org.w3c.dom.Element
    public TypeInfo getSchemaTypeInfo() {
    }

    @Override  // org.w3c.dom.Element
    public String getTagName() {
    }

    @Override  // org.w3c.dom.Node
    public String getTextContent() throws DOMException {
    }

    @Override  // org.w3c.dom.Node
    public Object getUserData(String s) {
    }

    @Override  // org.w3c.dom.Element
    public boolean hasAttribute(String s) {
    }

    @Override  // org.w3c.dom.Element
    public boolean hasAttributeNS(String s, String s1) {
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
    }

    @Override  // org.w3c.dom.Node
    public boolean isSameNode(Node node0) {
    }

    @Override  // org.w3c.dom.Node
    public boolean isSupported(String s, String s1) {
    }

    @Override  // org.w3c.dom.Node
    public String lookupNamespaceURI(String s) {
        DOMNodeHelper.notSupported();
        return null;
    }

    @Override  // org.w3c.dom.Node
    public String lookupPrefix(String s) {
        DOMNodeHelper.notSupported();
        return null;
    }

    @Override  // org.w3c.dom.Element
    public void removeAttribute(String s) throws DOMException {
    }

    @Override  // org.w3c.dom.Element
    public void removeAttributeNS(String s, String s1) throws DOMException {
    }

    @Override  // org.w3c.dom.Element
    public Attr removeAttributeNode(Attr attr0) throws DOMException {
    }

    @Override  // org.w3c.dom.Node
    public Node removeChild(Node node0) throws DOMException {
    }

    @Override  // org.w3c.dom.Node
    public Node replaceChild(Node node0, Node node1) throws DOMException {
        this.checkNewChildNode(node0);
        return DOMNodeHelper.replaceChild(this, node0, node1);
    }

    @Override  // org.w3c.dom.Element
    public void setAttribute(String s, String s1) throws DOMException {
    }

    @Override  // org.w3c.dom.Element
    public void setAttributeNS(String s, String s1, String s2) throws DOMException {
    }

    @Override  // org.w3c.dom.Element
    public Attr setAttributeNode(Attr attr0) throws DOMException {
    }

    @Override  // org.w3c.dom.Element
    public Attr setAttributeNodeNS(Attr attr0) throws DOMException {
    }

    @Override  // org.w3c.dom.Element
    public void setIdAttribute(String s, boolean z) throws DOMException {
        DOMNodeHelper.notSupported();
    }

    @Override  // org.w3c.dom.Element
    public void setIdAttributeNS(String s, String s1, boolean z) throws DOMException {
        DOMNodeHelper.notSupported();
    }

    @Override  // org.w3c.dom.Element
    public void setIdAttributeNode(Attr attr0, boolean z) throws DOMException {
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

