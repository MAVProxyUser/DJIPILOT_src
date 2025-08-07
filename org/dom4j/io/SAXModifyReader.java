package org.dom4j.io;

import org.dom4j.DocumentFactory;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;

class SAXModifyReader extends SAXReader {
    private boolean pruneElements;
    private XMLWriter xmlWriter;

    public SAXModifyReader() {
    }

    public SAXModifyReader(String s) throws SAXException {
    }

    public SAXModifyReader(String s, boolean z) throws SAXException {
    }

    public SAXModifyReader(DocumentFactory documentFactory0) {
    }

    public SAXModifyReader(DocumentFactory documentFactory0, boolean z) {
    }

    public SAXModifyReader(XMLReader xMLReader0) {
    }

    public SAXModifyReader(XMLReader xMLReader0, boolean z) {
    }

    public SAXModifyReader(boolean z) {
    }

    @Override  // org.dom4j.io.SAXReader
    protected SAXContentHandler createContentHandler(XMLReader xMLReader0) {
    }

    protected XMLWriter getXMLWriter() {
    }

    public boolean isPruneElements() {
    }

    public void setPruneElements(boolean z) {
    }

    public void setXMLWriter(XMLWriter xMLWriter0) {
        this.xmlWriter = xMLWriter0;
    }
}

