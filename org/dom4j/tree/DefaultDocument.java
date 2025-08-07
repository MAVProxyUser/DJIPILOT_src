package org.dom4j.tree;

import java.util.List;
import org.dom4j.Document;
import org.dom4j.DocumentFactory;
import org.dom4j.DocumentType;
import org.dom4j.Element;
import org.dom4j.Node;
import org.dom4j.ProcessingInstruction;
import org.xml.sax.EntityResolver;

public class DefaultDocument extends AbstractDocument {
    private List content;
    private DocumentType docType;
    private DocumentFactory documentFactory;
    private transient EntityResolver entityResolver;
    private String name;
    private Element rootElement;

    public DefaultDocument() {
    }

    public DefaultDocument(String s) {
    }

    public DefaultDocument(String s, Element element0, DocumentType documentType0) {
        this.documentFactory = DocumentFactory.getInstance();
        this.name = s;
        this.rootElement = element0;
        this.docType = documentType0;
    }

    public DefaultDocument(DocumentType documentType0) {
    }

    public DefaultDocument(Element element0) {
    }

    public DefaultDocument(Element element0, DocumentType documentType0) {
        this.documentFactory = DocumentFactory.getInstance();
        this.rootElement = element0;
        this.docType = documentType0;
    }

    @Override  // org.dom4j.Document
    public Document addDocType(String s, String s1, String s2) {
    }

    @Override  // org.dom4j.tree.AbstractBranch
    protected void addNode(int v, Node node0) {
    }

    @Override  // org.dom4j.tree.AbstractBranch
    protected void addNode(Node node0) {
    }

    @Override  // org.dom4j.Branch
    public void clearContent() {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public Object clone() {
    }

    @Override  // org.dom4j.tree.AbstractBranch
    protected List contentList() {
    }

    @Override  // org.dom4j.Document
    public DocumentType getDocType() {
        return this.docType;
    }

    @Override  // org.dom4j.tree.AbstractNode
    protected DocumentFactory getDocumentFactory() {
        return this.documentFactory;
    }

    @Override  // org.dom4j.Document
    public EntityResolver getEntityResolver() {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public String getName() {
    }

    @Override  // org.dom4j.Document
    public Element getRootElement() {
    }

    @Override  // org.dom4j.tree.AbstractDocument
    public String getXMLEncoding() {
        return this.encoding;
    }

    @Override  // org.dom4j.Branch
    public ProcessingInstruction processingInstruction(String s) {
    }

    @Override  // org.dom4j.Branch
    public List processingInstructions() {
    }

    @Override  // org.dom4j.Branch
    public List processingInstructions(String s) {
    }

    @Override  // org.dom4j.tree.AbstractBranch
    protected boolean removeNode(Node node0) {
    }

    @Override  // org.dom4j.Branch
    public boolean removeProcessingInstruction(String s) {
    }

    @Override  // org.dom4j.tree.AbstractDocument
    protected void rootElementAdded(Element element0) {
    }

    @Override  // org.dom4j.Branch
    public void setContent(List list0) {
    }

    @Override  // org.dom4j.Document
    public void setDocType(DocumentType documentType0) {
    }

    public void setDocumentFactory(DocumentFactory documentFactory0) {
    }

    @Override  // org.dom4j.Document
    public void setEntityResolver(EntityResolver entityResolver0) {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public void setName(String s) {
    }
}

