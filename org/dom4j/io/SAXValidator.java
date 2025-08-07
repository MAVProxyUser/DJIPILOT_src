package org.dom4j.io;

import org.dom4j.Document;
import org.xml.sax.ErrorHandler;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;

public class SAXValidator {
    private ErrorHandler errorHandler;
    private XMLReader xmlReader;

    public SAXValidator() {
    }

    public SAXValidator(XMLReader xMLReader0) {
    }

    protected void configureReader() throws SAXException {
    }

    protected XMLReader createXMLReader() throws SAXException {
    }

    public ErrorHandler getErrorHandler() {
    }

    public XMLReader getXMLReader() throws SAXException {
    }

    public void setErrorHandler(ErrorHandler errorHandler0) {
        this.errorHandler = errorHandler0;
    }

    public void setXMLReader(XMLReader xMLReader0) throws SAXException {
    }

    public void validate(Document document0) throws SAXException {
    }
}

