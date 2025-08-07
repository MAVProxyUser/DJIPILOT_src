package org.dom4j;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import org.dom4j.rule.Pattern;
import org.dom4j.tree.DefaultAttribute;
import org.dom4j.tree.DefaultProcessingInstruction;
import org.dom4j.tree.QNameCache;
import org.dom4j.util.SingletonStrategy;
import org.jaxen.VariableContext;

public class DocumentFactory implements Serializable {
    protected transient QNameCache cache;
    private static SingletonStrategy singleton;
    private Map xpathNamespaceURIs;

    static {
    }

    public Attribute createAttribute(Element element0, String s, String s1) {
    }

    public Attribute createAttribute(Element element0, QName qName0, String s) {
        return new DefaultAttribute(qName0, s);
    }

    public CDATA createCDATA(String s) {
    }

    public Comment createComment(String s) {
    }

    public DocumentType createDocType(String s, String s1, String s2) {
    }

    public Document createDocument() {
    }

    public Document createDocument(String s) {
    }

    public Document createDocument(Element element0) {
    }

    public Element createElement(String s) {
        return this.createElement(this.createQName(s));
    }

    public Element createElement(String s, String s1) {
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
        return new DefaultProcessingInstruction(s, s1);
    }

    public ProcessingInstruction createProcessingInstruction(String s, Map map0) {
        return new DefaultProcessingInstruction(s, map0);
    }

    public QName createQName(String s) {
    }

    public QName createQName(String s, String s1) {
    }

    public QName createQName(String s, String s1, String s2) {
        return this.cache.get(s, Namespace.get(s1, s2));
    }

    public QName createQName(String s, Namespace namespace0) {
    }

    protected QNameCache createQNameCache() {
    }

    protected static DocumentFactory createSingleton(String s) {
    }

    private static SingletonStrategy createSingleton() {
    }

    public Text createText(String s) {
    }

    public XPath createXPath(String s) throws InvalidXPathException {
    }

    public XPath createXPath(String s, VariableContext variableContext0) {
    }

    public NodeFilter createXPathFilter(String s) {
    }

    public NodeFilter createXPathFilter(String s, VariableContext variableContext0) {
    }

    public static DocumentFactory getInstance() {
    }

    public List getQNames() {
        return this.cache.getQNames();
    }

    public Map getXPathNamespaceURIs() {
    }

    protected void init() {
    }

    protected QName intern(QName qName0) {
    }

    private void readObject(ObjectInputStream objectInputStream0) throws IOException, ClassNotFoundException {
    }

    public void setXPathNamespaceURIs(Map map0) {
    }
}

