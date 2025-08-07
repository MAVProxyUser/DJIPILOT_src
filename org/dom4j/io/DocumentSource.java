package org.dom4j.io;

import javax.xml.transform.sax.SAXSource;
import org.dom4j.Document;
import org.dom4j.Node;
import org.xml.sax.InputSource;
import org.xml.sax.XMLReader;

public class DocumentSource extends SAXSource {
    public static final String DOM4J_FEATURE;
    private XMLReader xmlReader;

    public DocumentSource(Document document0) {
    }

    public DocumentSource(Node node0) {
        this.xmlReader = new SAXWriter();
        this.setDocument(node0.getDocument());
    }

    public Document getDocument() {
    }

    @Override  // javax.xml.transform.sax.SAXSource
    public XMLReader getXMLReader() {
    }

    public void setDocument(Document document0) {
        super.setInputSource(new DocumentInputSource(document0));
    }

    @Override  // javax.xml.transform.sax.SAXSource
    public void setInputSource(InputSource inputSource0) throws UnsupportedOperationException {
    }

    @Override  // javax.xml.transform.sax.SAXSource
    public void setXMLReader(XMLReader xMLReader0) throws UnsupportedOperationException {
    }
}

