package org.dom4j.io;

import java.util.List;
import org.dom4j.Attribute;
import org.dom4j.CDATA;
import org.dom4j.Comment;
import org.dom4j.DocumentException;
import org.dom4j.Element;
import org.dom4j.Entity;
import org.dom4j.Namespace;
import org.dom4j.ProcessingInstruction;
import org.dom4j.tree.NamespaceStack;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class DOMWriter {
    private static final String[] DEFAULT_DOM_DOCUMENT_CLASSES;
    private Class domDocumentClass;
    private static boolean loggedWarning;
    private NamespaceStack namespaceStack;

    static {
    }

    public DOMWriter() {
    }

    public DOMWriter(Class class0) {
    }

    protected void appendDOMTree(Document document0, Node node0, String s) {
    }

    protected void appendDOMTree(Document document0, Node node0, List list0) {
    }

    protected void appendDOMTree(Document document0, Node node0, CDATA cDATA0) {
    }

    protected void appendDOMTree(Document document0, Node node0, Comment comment0) {
    }

    protected void appendDOMTree(Document document0, Node node0, Element element0) {
        org.w3c.dom.Element element1 = document0.createElementNS(element0.getNamespaceURI(), element0.getQualifiedName());
        int v = this.namespaceStack.size();
        Namespace namespace0 = element0.getNamespace();
        if(this.isNamespaceDeclaration(namespace0)) {
            this.namespaceStack.push(namespace0);
            this.writeNamespace(element1, namespace0);
        }
        List list0 = element0.declaredNamespaces();
        int v2 = list0.size();
        for(int v1 = 0; v1 < v2; ++v1) {
            Namespace namespace1 = (Namespace)list0.get(v1);
            if(this.isNamespaceDeclaration(namespace1)) {
                this.namespaceStack.push(namespace1);
                this.writeNamespace(element1, namespace1);
            }
        }
        for(Object object0: element0.attributes()) {
            element1.setAttributeNS(((Attribute)object0).getNamespaceURI(), ((Attribute)object0).getQualifiedName(), ((Attribute)object0).getValue());
        }
        this.appendDOMTree(document0, element1, element0.content());
        node0.appendChild(element1);
        while(this.namespaceStack.size() > v) {
            this.namespaceStack.pop();
        }
    }

    protected void appendDOMTree(Document document0, Node node0, Entity entity0) {
        node0.appendChild(document0.createEntityReference(entity0.getName()));
    }

    protected void appendDOMTree(Document document0, Node node0, ProcessingInstruction processingInstruction0) {
    }

    protected String attributeNameForNamespace(Namespace namespace0) {
    }

    protected Document createDomDocument(org.dom4j.Document document0) throws DocumentException {
    }

    protected Document createDomDocument(org.dom4j.Document document0, DOMImplementation dOMImplementation0) throws DocumentException {
    }

    protected Document createDomDocumentViaJAXP() throws DocumentException {
    }

    public Class getDomDocumentClass() throws DocumentException {
    }

    protected boolean isNamespaceDeclaration(Namespace namespace0) {
    }

    protected void resetNamespaceStack() {
    }

    public void setDomDocumentClass(Class class0) {
        this.domDocumentClass = class0;
    }

    public void setDomDocumentClassName(String s) throws DocumentException {
    }

    public Document write(org.dom4j.Document document0) throws DocumentException {
    }

    public Document write(org.dom4j.Document document0, DOMImplementation dOMImplementation0) throws DocumentException {
    }

    protected void writeNamespace(org.w3c.dom.Element element0, Namespace namespace0) {
    }
}

