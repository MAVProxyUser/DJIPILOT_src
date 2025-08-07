package org.dom4j.io;

import org.dom4j.Document;
import org.dom4j.Element;
import org.dom4j.Namespace;
import org.dom4j.dom.DOMDocumentFactory;
import org.dom4j.dom.DOMElement;
import org.dom4j.dom.DOMText;
import org.dom4j.tree.NamespaceStack;
import org.xml.sax.Attributes;
import org.xml.sax.EntityResolver;
import org.xml.sax.InputSource;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.ext.LexicalHandler;
import org.xml.sax.helpers.DefaultHandler;

public class DOMSAXContentHandler extends DefaultHandler implements LexicalHandler {
    private StringBuffer cdataText;
    private Element currentElement;
    private int declaredNamespaceIndex;
    private Document document;
    private DOMDocumentFactory documentFactory;
    private ElementStack elementStack;
    private EntityResolver entityResolver;
    private boolean ignoreComments;
    private InputSource inputSource;
    private boolean insideCDATASection;
    private Locator locator;
    private boolean mergeAdjacentText;
    private NamespaceStack namespaceStack;
    private boolean stripWhitespaceText;
    private StringBuffer textBuffer;
    private boolean textInTextBuffer;

    public DOMSAXContentHandler() {
    }

    public DOMSAXContentHandler(DOMDocumentFactory dOMDocumentFactory0) {
    }

    protected void addAttributes(Element element0, Attributes attributes0) {
    }

    protected void addDeclaredNamespaces(Element element0) {
    }

    protected String attributeNameForNamespace(Namespace namespace0) {
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void characters(char[] arr_c, int v, int v1) throws SAXException {
        if(v1 == 0) {
            return;
        }
        if(this.currentElement != null) {
            if(this.insideCDATASection) {
                if((this.mergeAdjacentText) && (this.textInTextBuffer)) {
                    this.completeCurrentTextNode();
                }
                this.cdataText.append(new String(arr_c, v, v1));
                return;
            }
            if(this.mergeAdjacentText) {
                this.textBuffer.append(arr_c, v, v1);
                this.textInTextBuffer = true;
                return;
            }
            DOMText dOMText0 = new DOMText(new String(arr_c, v, v1));
            ((DOMElement)this.currentElement).add(dOMText0);
        }
    }

    @Override  // org.xml.sax.ext.LexicalHandler
    public void comment(char[] arr_c, int v, int v1) throws SAXException {
    }

    protected void completeCurrentTextNode() {
    }

    protected Document createDocument() {
    }

    protected ElementStack createElementStack() {
    }

    @Override  // org.xml.sax.ext.LexicalHandler
    public void endCDATA() throws SAXException {
    }

    @Override  // org.xml.sax.ext.LexicalHandler
    public void endDTD() throws SAXException {
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void endDocument() throws SAXException {
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void endElement(String s, String s1, String s2) throws SAXException {
    }

    @Override  // org.xml.sax.ext.LexicalHandler
    public void endEntity(String s) throws SAXException {
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void endPrefixMapping(String s) throws SAXException {
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void error(SAXParseException sAXParseException0) throws SAXException {
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void fatalError(SAXParseException sAXParseException0) throws SAXException {
    }

    public org.w3c.dom.Document getDocument() {
    }

    public ElementStack getElementStack() {
    }

    private String getEncoding() {
    }

    public EntityResolver getEntityResolver() {
    }

    public InputSource getInputSource() {
    }

    public boolean isIgnoreComments() {
    }

    public boolean isMergeAdjacentText() {
    }

    public boolean isStripWhitespaceText() {
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void processingInstruction(String s, String s1) throws SAXException {
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void setDocumentLocator(Locator locator0) {
        this.locator = locator0;
    }

    public void setElementStack(ElementStack elementStack0) {
    }

    public void setEntityResolver(EntityResolver entityResolver0) {
    }

    public void setIgnoreComments(boolean z) {
        this.ignoreComments = z;
    }

    public void setInputSource(InputSource inputSource0) {
        this.inputSource = inputSource0;
    }

    public void setMergeAdjacentText(boolean z) {
    }

    public void setStripWhitespaceText(boolean z) {
    }

    @Override  // org.xml.sax.ext.LexicalHandler
    public void startCDATA() throws SAXException {
    }

    @Override  // org.xml.sax.ext.LexicalHandler
    public void startDTD(String s, String s1, String s2) throws SAXException {
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void startDocument() throws SAXException {
        this.document = null;
        this.currentElement = null;
        this.elementStack.clear();
        this.namespaceStack.clear();
        this.declaredNamespaceIndex = 0;
        if((this.mergeAdjacentText) && this.textBuffer == null) {
            this.textBuffer = new StringBuffer();
        }
        this.textInTextBuffer = false;
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void startElement(String s, String s1, String s2, Attributes attributes0) throws SAXException {
    }

    @Override  // org.xml.sax.ext.LexicalHandler
    public void startEntity(String s) throws SAXException {
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void startPrefixMapping(String s, String s1) throws SAXException {
        this.namespaceStack.push(s, s1);
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void warning(SAXParseException sAXParseException0) throws SAXException {
    }
}

