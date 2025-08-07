package org.dom4j.io;

import java.io.File;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import java.util.HashMap;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.DocumentFactory;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;

public class SAXModifier {
    private HashMap modifiers;
    private SAXModifyReader modifyReader;
    private boolean pruneElements;
    private XMLReader xmlReader;
    private XMLWriter xmlWriter;

    public SAXModifier() {
    }

    public SAXModifier(XMLReader xMLReader0) {
    }

    public SAXModifier(XMLReader xMLReader0, boolean z) {
    }

    public SAXModifier(boolean z) {
    }

    public void addModifier(String s, ElementModifier elementModifier0) {
    }

    public DocumentFactory getDocumentFactory() {
    }

    private SAXModifyReader getSAXModifyReader() {
    }

    private XMLReader getXMLReader() throws SAXException {
    }

    public XMLWriter getXMLWriter() {
    }

    private SAXReader installModifyReader() throws DocumentException {
    }

    public boolean isPruneElements() {
    }

    public Document modify(File file0) throws DocumentException {
    }

    public Document modify(InputStream inputStream0) throws DocumentException {
    }

    public Document modify(InputStream inputStream0, String s) throws DocumentException {
        try {
            return this.installModifyReader().read(inputStream0);
        }
        catch(SAXModifyException sAXModifyException0) {
            Throwable throwable0 = sAXModifyException0.getCause();
            throw new DocumentException(throwable0.getMessage(), throwable0);
        }
    }

    public Document modify(Reader reader0) throws DocumentException {
    }

    public Document modify(Reader reader0, String s) throws DocumentException {
    }

    public Document modify(String s) throws DocumentException {
        try {
            return this.installModifyReader().read(s);
        }
        catch(SAXModifyException sAXModifyException0) {
            Throwable throwable0 = sAXModifyException0.getCause();
            throw new DocumentException(throwable0.getMessage(), throwable0);
        }
    }

    public Document modify(URL uRL0) throws DocumentException {
    }

    public Document modify(InputSource inputSource0) throws DocumentException {
    }

    public void removeModifier(String s) {
    }

    public void resetModifiers() {
    }

    public void setDocumentFactory(DocumentFactory documentFactory0) {
    }

    public void setXMLWriter(XMLWriter xMLWriter0) {
        this.xmlWriter = xMLWriter0;
    }
}

