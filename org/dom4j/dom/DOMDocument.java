package org.dom4j.dom;

import java.util.ArrayList;
import org.dom4j.DocumentFactory;
import org.dom4j.tree.DefaultDocument;
import org.w3c.dom.Attr;
import org.w3c.dom.CDATASection;
import org.w3c.dom.Comment;
import org.w3c.dom.DOMConfiguration;
import org.w3c.dom.DOMException;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.w3c.dom.DocumentFragment;
import org.w3c.dom.DocumentType;
import org.w3c.dom.Element;
import org.w3c.dom.EntityReference;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.ProcessingInstruction;
import org.w3c.dom.Text;
import org.w3c.dom.UserDataHandler;

public class DOMDocument extends DefaultDocument implements Document {
    private static final DOMDocumentFactory DOCUMENT_FACTORY;

    static {
    }

    public DOMDocument() {
    }

    public DOMDocument(String s) {
    }

    public DOMDocument(String s, DOMElement dOMElement0, DOMDocumentType dOMDocumentType0) {
    }

    public DOMDocument(DOMDocumentType dOMDocumentType0) {
    }

    public DOMDocument(DOMElement dOMElement0) {
        super(dOMElement0);
        this.init();
    }

    public DOMDocument(DOMElement dOMElement0, DOMDocumentType dOMDocumentType0) {
    }

    @Override  // org.w3c.dom.Document
    public Node adoptNode(Node node0) throws DOMException {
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
    }

    @Override  // org.w3c.dom.Document
    public Attr createAttribute(String s) throws DOMException {
    }

    @Override  // org.w3c.dom.Document
    public Attr createAttributeNS(String s, String s1) throws DOMException {
    }

    @Override  // org.w3c.dom.Document
    public CDATASection createCDATASection(String s) throws DOMException {
    }

    @Override  // org.w3c.dom.Document
    public Comment createComment(String s) {
    }

    @Override  // org.w3c.dom.Document
    public DocumentFragment createDocumentFragment() {
    }

    @Override  // org.w3c.dom.Document
    public Element createElement(String s) throws DOMException {
    }

    @Override  // org.w3c.dom.Document
    public Element createElementNS(String s, String s1) throws DOMException {
    }

    @Override  // org.w3c.dom.Document
    public EntityReference createEntityReference(String s) throws DOMException {
    }

    @Override  // org.w3c.dom.Document
    public ProcessingInstruction createProcessingInstruction(String s, String s1) throws DOMException {
    }

    @Override  // org.w3c.dom.Document
    public Text createTextNode(String s) {
        return (Text)this.getDocumentFactory().createText(s);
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

    @Override  // org.w3c.dom.Document
    public DocumentType getDoctype() {
        return DOMNodeHelper.asDOMDocumentType(this.getDocType());
    }

    @Override  // org.w3c.dom.Document
    public Element getDocumentElement() {
    }

    @Override  // org.dom4j.tree.DefaultDocument
    public DocumentFactory getDocumentFactory() {
    }

    @Override  // org.w3c.dom.Document
    public String getDocumentURI() {
    }

    @Override  // org.w3c.dom.Document
    public DOMConfiguration getDomConfig() {
    }

    @Override  // org.w3c.dom.Document
    public Element getElementById(String s) {
    }

    @Override  // org.w3c.dom.Document
    public NodeList getElementsByTagName(String s) {
        ArrayList arrayList0 = new ArrayList();
        DOMNodeHelper.appendElementsByTagName(arrayList0, this, s);
        return DOMNodeHelper.createNodeList(arrayList0);
    }

    @Override  // org.w3c.dom.Document
    public NodeList getElementsByTagNameNS(String s, String s1) {
    }

    @Override  // org.w3c.dom.Node
    public Object getFeature(String s, String s1) {
    }

    @Override  // org.w3c.dom.Node
    public Node getFirstChild() {
    }

    @Override  // org.w3c.dom.Document
    public DOMImplementation getImplementation() {
        return (this.getDocumentFactory() instanceof DOMImplementation) ? ((DOMImplementation)this.getDocumentFactory()) : DOMDocument.DOCUMENT_FACTORY;
    }

    @Override  // org.w3c.dom.Document
    public String getInputEncoding() {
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
        return DOMNodeHelper.getNextSibling(this);
    }

    @Override  // org.w3c.dom.Node
    public String getNodeName() {
    }

    @Override  // org.w3c.dom.Node
    public String getNodeValue() throws DOMException {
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
    }

    @Override  // org.w3c.dom.Document
    public boolean getStrictErrorChecking() {
    }

    @Override  // org.w3c.dom.Node
    public String getTextContent() throws DOMException {
    }

    @Override  // org.w3c.dom.Node
    public Object getUserData(String s) {
    }

    @Override  // org.w3c.dom.Document
    public String getXmlEncoding() {
        DOMNodeHelper.notSupported();
        return null;
    }

    @Override  // org.w3c.dom.Document
    public boolean getXmlStandalone() {
    }

    @Override  // org.w3c.dom.Document
    public String getXmlVersion() {
        DOMNodeHelper.notSupported();
        return null;
    }

    @Override  // org.w3c.dom.Node
    public boolean hasAttributes() {
    }

    @Override  // org.w3c.dom.Node
    public boolean hasChildNodes() {
    }

    @Override  // org.w3c.dom.Document
    public Node importNode(Node node0, boolean z) throws DOMException {
    }

    private void init() {
    }

    @Override  // org.w3c.dom.Node
    public Node insertBefore(Node node0, Node node1) throws DOMException {
    }

    @Override  // org.w3c.dom.Node
    public boolean isDefaultNamespace(String s) {
    }

    @Override  // org.w3c.dom.Node
    public boolean isEqualNode(Node node0) {
    }

    @Override  // org.w3c.dom.Node
    public boolean isSameNode(Node node0) {
        DOMNodeHelper.notSupported();
        return false;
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

    @Override  // org.w3c.dom.Document
    public void normalizeDocument() {
        DOMNodeHelper.notSupported();
    }

    @Override  // org.w3c.dom.Node
    public Node removeChild(Node node0) throws DOMException {
    }

    @Override  // org.w3c.dom.Document
    public Node renameNode(Node node0, String s, String s1) throws DOMException {
        DOMNodeHelper.notSupported();
        return null;
    }

    @Override  // org.w3c.dom.Node
    public Node replaceChild(Node node0, Node node1) throws DOMException {
    }

    @Override  // org.w3c.dom.Document
    public void setDocumentURI(String s) {
    }

    @Override  // org.w3c.dom.Node
    public void setNodeValue(String s) throws DOMException {
    }

    @Override  // org.w3c.dom.Node
    public void setPrefix(String s) throws DOMException {
    }

    @Override  // org.w3c.dom.Document
    public void setStrictErrorChecking(boolean z) {
    }

    @Override  // org.w3c.dom.Node
    public void setTextContent(String s) throws DOMException {
    }

    @Override  // org.w3c.dom.Node
    public Object setUserData(String s, Object object0, UserDataHandler userDataHandler0) {
    }

    @Override  // org.w3c.dom.Document
    public void setXmlStandalone(boolean z) throws DOMException {
    }

    @Override  // org.w3c.dom.Document
    public void setXmlVersion(String s) throws DOMException {
    }

    public boolean supports(String s, String s1) {
    }
}

