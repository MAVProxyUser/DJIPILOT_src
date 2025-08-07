package org.dom4j.io;

import java.util.Map;
import org.dom4j.Branch;
import org.dom4j.CDATA;
import org.dom4j.Comment;
import org.dom4j.Document;
import org.dom4j.Element;
import org.dom4j.Entity;
import org.dom4j.Namespace;
import org.dom4j.Node;
import org.dom4j.ProcessingInstruction;
import org.dom4j.tree.NamespaceStack;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.DTDHandler;
import org.xml.sax.EntityResolver;
import org.xml.sax.ErrorHandler;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.SAXNotRecognizedException;
import org.xml.sax.SAXNotSupportedException;
import org.xml.sax.XMLReader;
import org.xml.sax.ext.LexicalHandler;
import org.xml.sax.helpers.AttributesImpl;

public class SAXWriter implements XMLReader {
    protected static final String FEATURE_NAMESPACES;
    protected static final String FEATURE_NAMESPACE_PREFIXES;
    protected static final String[] LEXICAL_HANDLER_NAMES;
    private AttributesImpl attributes;
    private ContentHandler contentHandler;
    private boolean declareNamespaceAttributes;
    private DTDHandler dtdHandler;
    private EntityResolver entityResolver;
    private ErrorHandler errorHandler;
    private Map features;
    private LexicalHandler lexicalHandler;
    private Map properties;

    static {
    }

    public SAXWriter() {
    }

    public SAXWriter(ContentHandler contentHandler0) {
    }

    public SAXWriter(ContentHandler contentHandler0, LexicalHandler lexicalHandler0) {
    }

    public SAXWriter(ContentHandler contentHandler0, LexicalHandler lexicalHandler0, EntityResolver entityResolver0) {
        this.contentHandler = contentHandler0;
        this.lexicalHandler = lexicalHandler0;
        this.entityResolver = entityResolver0;
    }

    protected AttributesImpl addNamespaceAttribute(AttributesImpl attributesImpl0, Namespace namespace0) {
    }

    protected void checkForNullHandlers() {
    }

    protected Attributes createAttributes(Element element0, Attributes attributes0) throws SAXException {
    }

    protected void documentLocator(Document document0) throws SAXException {
    }

    protected void dtdHandler(Document document0) throws SAXException {
    }

    protected void endDocument() throws SAXException {
    }

    protected void endElement(Element element0) throws SAXException {
    }

    protected void endPrefixMapping(NamespaceStack namespaceStack0, int v) throws SAXException {
        while(namespaceStack0.size() > v) {
            Namespace namespace0 = namespaceStack0.pop();
            if(namespace0 == null) {
                continue;
            }
            this.contentHandler.endPrefixMapping(namespace0.getPrefix());
        }
    }

    protected void entityResolver(Document document0) throws SAXException {
    }

    @Override  // org.xml.sax.XMLReader
    public ContentHandler getContentHandler() {
        return this.contentHandler;
    }

    @Override  // org.xml.sax.XMLReader
    public DTDHandler getDTDHandler() {
    }

    @Override  // org.xml.sax.XMLReader
    public EntityResolver getEntityResolver() {
    }

    @Override  // org.xml.sax.XMLReader
    public ErrorHandler getErrorHandler() {
        return this.errorHandler;
    }

    @Override  // org.xml.sax.XMLReader
    public boolean getFeature(String s) throws SAXNotRecognizedException, SAXNotSupportedException {
    }

    public LexicalHandler getLexicalHandler() {
    }

    @Override  // org.xml.sax.XMLReader
    public Object getProperty(String s) throws SAXNotRecognizedException, SAXNotSupportedException {
    }

    public boolean isDeclareNamespaceAttributes() {
    }

    protected boolean isIgnoreableNamespace(Namespace namespace0, NamespaceStack namespaceStack0) {
    }

    @Override  // org.xml.sax.XMLReader
    public void parse(String s) throws SAXNotSupportedException {
    }

    @Override  // org.xml.sax.XMLReader
    public void parse(InputSource inputSource0) throws SAXException {
    }

    @Override  // org.xml.sax.XMLReader
    public void setContentHandler(ContentHandler contentHandler0) {
    }

    @Override  // org.xml.sax.XMLReader
    public void setDTDHandler(DTDHandler dTDHandler0) {
        this.dtdHandler = dTDHandler0;
    }

    public void setDeclareNamespaceAttributes(boolean z) {
    }

    @Override  // org.xml.sax.XMLReader
    public void setEntityResolver(EntityResolver entityResolver0) {
        this.entityResolver = entityResolver0;
    }

    @Override  // org.xml.sax.XMLReader
    public void setErrorHandler(ErrorHandler errorHandler0) {
        this.errorHandler = errorHandler0;
    }

    @Override  // org.xml.sax.XMLReader
    public void setFeature(String s, boolean z) throws SAXNotRecognizedException, SAXNotSupportedException {
    }

    public void setLexicalHandler(LexicalHandler lexicalHandler0) {
    }

    @Override  // org.xml.sax.XMLReader
    public void setProperty(String s, Object object0) {
    }

    public void setXMLReader(XMLReader xMLReader0) {
    }

    protected void startDocument() throws SAXException {
    }

    protected void startElement(Element element0, AttributesImpl attributesImpl0) throws SAXException {
    }

    protected AttributesImpl startPrefixMapping(Element element0, NamespaceStack namespaceStack0) throws SAXException {
    }

    public void write(String s) throws SAXException {
    }

    public void write(CDATA cDATA0) throws SAXException {
    }

    public void write(Comment comment0) throws SAXException {
        if(this.lexicalHandler != null) {
            char[] arr_c = comment0.getText().toCharArray();
            this.lexicalHandler.comment(arr_c, 0, arr_c.length);
        }
    }

    public void write(Document document0) throws SAXException {
    }

    public void write(Element element0) throws SAXException {
    }

    protected void write(Element element0, NamespaceStack namespaceStack0) throws SAXException {
        this.startElement(element0, this.startPrefixMapping(element0, namespaceStack0));
        this.writeContent(element0, namespaceStack0);
        this.endElement(element0);
        this.endPrefixMapping(namespaceStack0, namespaceStack0.size());
    }

    public void write(Entity entity0) throws SAXException {
        String s = entity0.getText();
        if(this.lexicalHandler != null) {
            String s1 = entity0.getName();
            this.lexicalHandler.startEntity(s1);
            this.write(s);
            this.lexicalHandler.endEntity(s1);
            return;
        }
        this.write(s);
    }

    public void write(Node node0) throws SAXException {
    }

    public void write(ProcessingInstruction processingInstruction0) throws SAXException {
    }

    public void writeClose(Element element0) throws SAXException {
    }

    protected void writeContent(Branch branch0, NamespaceStack namespaceStack0) throws SAXException {
    }

    public void writeOpen(Element element0) throws SAXException {
    }
}

