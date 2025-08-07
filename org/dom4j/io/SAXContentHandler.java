package org.dom4j.io;

import java.util.ArrayList;
import java.util.List;
import org.dom4j.Document;
import org.dom4j.DocumentFactory;
import org.dom4j.DocumentType;
import org.dom4j.Element;
import org.dom4j.ElementHandler;
import org.dom4j.dtd.Decl;
import org.dom4j.dtd.ExternalEntityDecl;
import org.dom4j.tree.NamespaceStack;
import org.xml.sax.Attributes;
import org.xml.sax.DTDHandler;
import org.xml.sax.EntityResolver;
import org.xml.sax.InputSource;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.ext.DeclHandler;
import org.xml.sax.ext.LexicalHandler;
import org.xml.sax.helpers.DefaultHandler;

public class SAXContentHandler extends DefaultHandler implements DTDHandler, DeclHandler, LexicalHandler {
    private StringBuffer cdataText;
    private Element currentElement;
    private int declaredNamespaceIndex;
    private Document document;
    private DocumentFactory documentFactory;
    private ElementHandler elementHandler;
    private ElementStack elementStack;
    private String entity;
    private int entityLevel;
    private EntityResolver entityResolver;
    private List externalDTDDeclarations;
    private boolean ignoreComments;
    private boolean includeExternalDTDDeclarations;
    private boolean includeInternalDTDDeclarations;
    private InputSource inputSource;
    private boolean insideCDATASection;
    private boolean insideDTDSection;
    private List internalDTDDeclarations;
    private boolean internalDTDsubset;
    private Locator locator;
    private boolean mergeAdjacentText;
    private NamespaceStack namespaceStack;
    private boolean stripWhitespaceText;
    private StringBuffer textBuffer;
    private boolean textInTextBuffer;

    public SAXContentHandler() {
    }

    public SAXContentHandler(DocumentFactory documentFactory0) {
    }

    public SAXContentHandler(DocumentFactory documentFactory0, ElementHandler elementHandler0) {
    }

    public SAXContentHandler(DocumentFactory documentFactory0, ElementHandler elementHandler0, ElementStack elementStack0) {
    }

    protected void addAttributes(Element element0, Attributes attributes0) {
    }

    protected void addDTDDeclaration(Decl decl0) {
    }

    protected void addDeclaredNamespaces(Element element0) {
    }

    protected void addExternalDTDDeclaration(Decl decl0) {
        if(this.externalDTDDeclarations == null) {
            this.externalDTDDeclarations = new ArrayList();
        }
        this.externalDTDDeclarations.add(decl0);
    }

    @Override  // org.xml.sax.ext.DeclHandler
    public void attributeDecl(String s, String s1, String s2, String s3, String s4) throws SAXException {
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void characters(char[] arr_c, int v, int v1) throws SAXException {
        if(v1 == 0) {
            return;
        }
        Element element0 = this.currentElement;
        if(element0 != null) {
            if(this.entity != null) {
                if((this.mergeAdjacentText) && (this.textInTextBuffer)) {
                    this.completeCurrentTextNode();
                }
                this.currentElement.addEntity(this.entity, new String(arr_c, v, v1));
                this.entity = null;
                return;
            }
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
            element0.addText(new String(arr_c, v, v1));
        }
    }

    @Override  // org.xml.sax.ext.LexicalHandler
    public void comment(char[] arr_c, int v, int v1) throws SAXException {
    }

    protected void completeCurrentTextNode() {
    }

    protected Document createDocument() {
        String s = this.getEncoding();
        Document document0 = this.documentFactory.createDocument(s);
        document0.setEntityResolver(this.entityResolver);
        InputSource inputSource0 = this.inputSource;
        if(inputSource0 != null) {
            document0.setName(inputSource0.getSystemId());
        }
        return document0;
    }

    protected ElementStack createElementStack() {
    }

    @Override  // org.xml.sax.ext.DeclHandler
    public void elementDecl(String s, String s1) throws SAXException {
    }

    @Override  // org.xml.sax.ext.LexicalHandler
    public void endCDATA() throws SAXException {
    }

    @Override  // org.xml.sax.ext.LexicalHandler
    public void endDTD() throws SAXException {
        this.insideDTDSection = false;
        DocumentType documentType0 = this.getDocument().getDocType();
        if(documentType0 != null) {
            List list0 = this.internalDTDDeclarations;
            if(list0 != null) {
                documentType0.setInternalDeclarations(list0);
            }
            List list1 = this.externalDTDDeclarations;
            if(list1 != null) {
                documentType0.setExternalDeclarations(list1);
            }
        }
        this.internalDTDDeclarations = null;
        this.externalDTDDeclarations = null;
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void endDocument() throws SAXException {
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void endElement(String s, String s1, String s2) throws SAXException {
        if((this.mergeAdjacentText) && (this.textInTextBuffer)) {
            this.completeCurrentTextNode();
        }
        ElementHandler elementHandler0 = this.elementHandler;
        if(elementHandler0 != null && this.currentElement != null) {
            elementHandler0.onEnd(this.elementStack);
        }
        this.elementStack.popElement();
        this.currentElement = this.elementStack.peekElement();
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

    @Override  // org.xml.sax.ext.DeclHandler
    public void externalEntityDecl(String s, String s1, String s2) throws SAXException {
        ExternalEntityDecl externalEntityDecl0 = new ExternalEntityDecl(s, s1, s2);
        if(this.internalDTDsubset) {
            if(this.includeInternalDTDDeclarations) {
                this.addDTDDeclaration(externalEntityDecl0);
                return;
            }
        }
        else if(this.includeExternalDTDDeclarations) {
            this.addExternalDTDDeclaration(externalEntityDecl0);
        }
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void fatalError(SAXParseException sAXParseException0) throws SAXException {
    }

    public Document getDocument() {
    }

    public ElementStack getElementStack() {
    }

    private String getEncoding() {
    }

    public EntityResolver getEntityResolver() {
    }

    public InputSource getInputSource() {
    }

    @Override  // org.xml.sax.ext.DeclHandler
    public void internalEntityDecl(String s, String s1) throws SAXException {
    }

    protected boolean isIgnorableEntity(String s) {
    }

    public boolean isIgnoreComments() {
        return this.ignoreComments;
    }

    public boolean isIncludeExternalDTDDeclarations() {
        return this.includeExternalDTDDeclarations;
    }

    public boolean isIncludeInternalDTDDeclarations() {
    }

    public boolean isMergeAdjacentText() {
    }

    public boolean isStripWhitespaceText() {
    }

    @Override  // org.xml.sax.helpers.DefaultHandler, org.xml.sax.DTDHandler
    public void notationDecl(String s, String s1, String s2) throws SAXException {
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void processingInstruction(String s, String s1) throws SAXException {
        if((this.mergeAdjacentText) && (this.textInTextBuffer)) {
            this.completeCurrentTextNode();
        }
        Element element0 = this.currentElement;
        if(element0 != null) {
            element0.addProcessingInstruction(s, s1);
            return;
        }
        this.getDocument().addProcessingInstruction(s, s1);
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void setDocumentLocator(Locator locator0) {
    }

    public void setElementStack(ElementStack elementStack0) {
    }

    public void setEntityResolver(EntityResolver entityResolver0) {
    }

    public void setIgnoreComments(boolean z) {
    }

    public void setIncludeExternalDTDDeclarations(boolean z) {
        this.includeExternalDTDDeclarations = z;
    }

    public void setIncludeInternalDTDDeclarations(boolean z) {
    }

    public void setInputSource(InputSource inputSource0) {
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
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void startElement(String s, String s1, String s2, Attributes attributes0) throws SAXException {
    }

    @Override  // org.xml.sax.ext.LexicalHandler
    public void startEntity(String s) throws SAXException {
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void startPrefixMapping(String s, String s1) throws SAXException {
    }

    @Override  // org.xml.sax.helpers.DefaultHandler, org.xml.sax.DTDHandler
    public void unparsedEntityDecl(String s, String s1, String s2, String s3) throws SAXException {
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void warning(SAXParseException sAXParseException0) throws SAXException {
    }
}

