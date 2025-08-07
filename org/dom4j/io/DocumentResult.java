package org.dom4j.io;

import javax.xml.transform.sax.SAXResult;
import org.dom4j.Document;
import org.xml.sax.ContentHandler;
import org.xml.sax.ext.LexicalHandler;

public class DocumentResult extends SAXResult {
    private SAXContentHandler contentHandler;

    public DocumentResult() {
    }

    public DocumentResult(SAXContentHandler sAXContentHandler0) {
    }

    public Document getDocument() {
    }

    @Override  // javax.xml.transform.sax.SAXResult
    public void setHandler(ContentHandler contentHandler0) {
    }

    @Override  // javax.xml.transform.sax.SAXResult
    public void setLexicalHandler(LexicalHandler lexicalHandler0) {
        if((lexicalHandler0 instanceof SAXContentHandler)) {
            this.contentHandler = (SAXContentHandler)lexicalHandler0;
            super.setLexicalHandler(this.contentHandler);
        }
    }
}

