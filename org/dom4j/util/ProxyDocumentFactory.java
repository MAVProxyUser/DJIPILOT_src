package org.dom4j.util;

import java.util.Map;
import org.dom4j.Attribute;
import org.dom4j.CDATA;
import org.dom4j.Comment;
import org.dom4j.Document;
import org.dom4j.DocumentFactory;
import org.dom4j.DocumentType;
import org.dom4j.Element;
import org.dom4j.Entity;
import org.dom4j.Namespace;
import org.dom4j.NodeFilter;
import org.dom4j.ProcessingInstruction;
import org.dom4j.QName;
import org.dom4j.Text;
import org.dom4j.XPath;
import org.dom4j.rule.Pattern;
import org.jaxen.VariableContext;

public abstract class ProxyDocumentFactory {
    private DocumentFactory proxy;

    public ProxyDocumentFactory() {
    }

    public ProxyDocumentFactory(DocumentFactory documentFactory0) {
    }

    public Attribute createAttribute(Element element0, String s, String s1) {
    }

    public Attribute createAttribute(Element element0, QName qName0, String s) {
        return this.proxy.createAttribute(element0, qName0, s);
    }

    public CDATA createCDATA(String s) {
    }

    public Comment createComment(String s) {
        return this.proxy.createComment(s);
    }

    public DocumentType createDocType(String s, String s1, String s2) {
        return this.proxy.createDocType(s, s1, s2);
    }

    public Document createDocument() {
    }

    public Document createDocument(Element element0) {
        return this.proxy.createDocument(element0);
    }

    public Element createElement(String s) {
    }

    public Element createElement(QName qName0) {
    }

    public Entity createEntity(String s, String s1) {
    }

    public Namespace createNamespace(String s, String s1) {
    }

    public Pattern createPattern(String s) {
    }

    public ProcessingInstruction createProcessingInstruction(String s, String s1) {
    }

    public ProcessingInstruction createProcessingInstruction(String s, Map map0) {
    }

    public QName createQName(String s) {
    }

    public QName createQName(String s, String s1) {
    }

    public QName createQName(String s, String s1, String s2) {
        return this.proxy.createQName(s, s1, s2);
    }

    public QName createQName(String s, Namespace namespace0) {
    }

    public Text createText(String s) {
        return this.proxy.createText(s);
    }

    public XPath createXPath(String s) {
    }

    public XPath createXPath(String s, VariableContext variableContext0) {
    }

    public NodeFilter createXPathFilter(String s) {
    }

    public NodeFilter createXPathFilter(String s, VariableContext variableContext0) {
        return this.proxy.createXPathFilter(s, variableContext0);
    }

    protected DocumentFactory getProxy() {
    }

    protected void setProxy(DocumentFactory documentFactory0) {
    }
}

