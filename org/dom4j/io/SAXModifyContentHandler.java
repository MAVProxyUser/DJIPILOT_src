package org.dom4j.io;

import org.dom4j.DocumentFactory;
import org.dom4j.ElementHandler;
import org.xml.sax.Attributes;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;

class SAXModifyContentHandler extends SAXContentHandler {
    private XMLWriter xmlWriter;

    public SAXModifyContentHandler() {
    }

    public SAXModifyContentHandler(DocumentFactory documentFactory0) {
        super(documentFactory0);
    }

    public SAXModifyContentHandler(DocumentFactory documentFactory0, ElementHandler elementHandler0) {
        super(documentFactory0, elementHandler0);
    }

    public SAXModifyContentHandler(DocumentFactory documentFactory0, ElementHandler elementHandler0, ElementStack elementStack0) {
    }

    private boolean activeHandlers() {
    }

    @Override  // org.dom4j.io.SAXContentHandler
    public void characters(char[] arr_c, int v, int v1) throws SAXException {
    }

    @Override  // org.dom4j.io.SAXContentHandler
    public void comment(char[] arr_c, int v, int v1) throws SAXException {
    }

    @Override  // org.dom4j.io.SAXContentHandler
    public void endCDATA() throws SAXException {
    }

    @Override  // org.dom4j.io.SAXContentHandler
    public void endDTD() throws SAXException {
    }

    @Override  // org.dom4j.io.SAXContentHandler
    public void endDocument() throws SAXException {
    }

    @Override  // org.dom4j.io.SAXContentHandler
    public void endElement(String s, String s1, String s2) throws SAXException {
    }

    @Override  // org.dom4j.io.SAXContentHandler
    public void endEntity(String s) throws SAXException {
    }

    @Override  // org.dom4j.io.SAXContentHandler
    public void endPrefixMapping(String s) throws SAXException {
    }

    protected XMLWriter getXMLWriter() {
        return this.xmlWriter;
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void ignorableWhitespace(char[] arr_c, int v, int v1) throws SAXException {
    }

    @Override  // org.dom4j.io.SAXContentHandler
    public void notationDecl(String s, String s1, String s2) throws SAXException {
    }

    @Override  // org.dom4j.io.SAXContentHandler
    public void processingInstruction(String s, String s1) throws SAXException {
    }

    @Override  // org.dom4j.io.SAXContentHandler
    public void setDocumentLocator(Locator locator0) {
    }

    public void setXMLWriter(XMLWriter xMLWriter0) {
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void skippedEntity(String s) throws SAXException {
    }

    @Override  // org.dom4j.io.SAXContentHandler
    public void startCDATA() throws SAXException {
    }

    @Override  // org.dom4j.io.SAXContentHandler
    public void startDTD(String s, String s1, String s2) throws SAXException {
    }

    @Override  // org.dom4j.io.SAXContentHandler
    public void startDocument() throws SAXException {
        super.startDocument();
        XMLWriter xMLWriter0 = this.xmlWriter;
        if(xMLWriter0 != null) {
            xMLWriter0.startDocument();
        }
    }

    @Override  // org.dom4j.io.SAXContentHandler
    public void startElement(String s, String s1, String s2, Attributes attributes0) throws SAXException {
        super.startElement(s, s1, s2, attributes0);
        if(!this.activeHandlers()) {
            XMLWriter xMLWriter0 = this.xmlWriter;
            if(xMLWriter0 != null) {
                xMLWriter0.startElement(s, s1, s2, attributes0);
            }
        }
    }

    @Override  // org.dom4j.io.SAXContentHandler
    public void startEntity(String s) throws SAXException {
    }

    @Override  // org.dom4j.io.SAXContentHandler
    public void startPrefixMapping(String s, String s1) throws SAXException {
    }

    @Override  // org.dom4j.io.SAXContentHandler
    public void unparsedEntityDecl(String s, String s1, String s2, String s3) throws SAXException {
    }
}

