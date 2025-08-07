package org.dom4j.io;

import javax.xml.transform.sax.SAXResult;
import org.w3c.dom.Document;
import org.xml.sax.ContentHandler;
import org.xml.sax.ext.LexicalHandler;

public class DOMDocumentResult extends SAXResult {
    private DOMSAXContentHandler contentHandler;

    public DOMDocumentResult() {
    }

    public DOMDocumentResult(DOMSAXContentHandler dOMSAXContentHandler0) {
    }

    public Document getDocument() {
    }

    @Override  // javax.xml.transform.sax.SAXResult
    public void setHandler(ContentHandler contentHandler0) {
    }

    @Override  // javax.xml.transform.sax.SAXResult
    public void setLexicalHandler(LexicalHandler lexicalHandler0) {
    }
}

