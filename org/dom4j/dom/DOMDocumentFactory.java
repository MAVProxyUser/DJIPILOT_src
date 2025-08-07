package org.dom4j.dom;

import java.util.Map;
import org.dom4j.Attribute;
import org.dom4j.CDATA;
import org.dom4j.Comment;
import org.dom4j.Document;
import org.dom4j.DocumentFactory;
import org.dom4j.Element;
import org.dom4j.Entity;
import org.dom4j.Namespace;
import org.dom4j.ProcessingInstruction;
import org.dom4j.QName;
import org.dom4j.Text;
import org.dom4j.util.SingletonStrategy;
import org.w3c.dom.DOMException;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.DocumentType;

public class DOMDocumentFactory extends DocumentFactory implements DOMImplementation {
    private static SingletonStrategy singleton;

    static {
    }

    protected DOMDocumentType asDocumentType(DocumentType documentType0) {
    }

    @Override  // org.dom4j.DocumentFactory
    public Attribute createAttribute(Element element0, QName qName0, String s) {
    }

    @Override  // org.dom4j.DocumentFactory
    public CDATA createCDATA(String s) {
    }

    @Override  // org.dom4j.DocumentFactory
    public Comment createComment(String s) {
    }

    @Override  // org.dom4j.DocumentFactory
    public org.dom4j.DocumentType createDocType(String s, String s1, String s2) {
    }

    @Override  // org.dom4j.DocumentFactory
    public Document createDocument() {
    }

    @Override  // org.w3c.dom.DOMImplementation
    public org.w3c.dom.Document createDocument(String s, String s1, DocumentType documentType0) throws DOMException {
        org.w3c.dom.Document document0 = documentType0 == null ? new DOMDocument() : new DOMDocument(this.asDocumentType(documentType0));
        ((DOMDocument)document0).addElement(this.createQName(s1, s));
        return document0;
    }

    @Override  // org.w3c.dom.DOMImplementation
    public DocumentType createDocumentType(String s, String s1, String s2) throws DOMException {
    }

    @Override  // org.dom4j.DocumentFactory
    public Element createElement(QName qName0) {
    }

    public Element createElement(QName qName0, int v) {
    }

    public Entity createEntity(String s) {
    }

    @Override  // org.dom4j.DocumentFactory
    public Entity createEntity(String s, String s1) {
        return new DOMEntityReference(s, s1);
    }

    @Override  // org.dom4j.DocumentFactory
    public Namespace createNamespace(String s, String s1) {
        return new DOMNamespace(s, s1);
    }

    @Override  // org.dom4j.DocumentFactory
    public ProcessingInstruction createProcessingInstruction(String s, String s1) {
    }

    @Override  // org.dom4j.DocumentFactory
    public ProcessingInstruction createProcessingInstruction(String s, Map map0) {
    }

    @Override  // org.dom4j.DocumentFactory
    public Text createText(String s) {
    }

    @Override  // org.w3c.dom.DOMImplementation
    public Object getFeature(String s, String s1) {
    }

    @Override  // org.dom4j.DocumentFactory
    public static DocumentFactory getInstance() {
        return (DocumentFactory)DOMDocumentFactory.singleton.instance();
    }

    @Override  // org.w3c.dom.DOMImplementation
    public boolean hasFeature(String s, String s1) {
    }
}

