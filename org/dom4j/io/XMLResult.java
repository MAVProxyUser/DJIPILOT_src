package org.dom4j.io;

import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import javax.xml.transform.sax.SAXResult;
import org.xml.sax.ContentHandler;
import org.xml.sax.ext.LexicalHandler;

public class XMLResult extends SAXResult {
    private XMLWriter xmlWriter;

    public XMLResult() {
    }

    public XMLResult(OutputStream outputStream0) throws UnsupportedEncodingException {
        this(new XMLWriter(outputStream0));
    }

    public XMLResult(OutputStream outputStream0, OutputFormat outputFormat0) throws UnsupportedEncodingException {
    }

    public XMLResult(Writer writer0) {
    }

    public XMLResult(Writer writer0, OutputFormat outputFormat0) {
        this(new XMLWriter(writer0, outputFormat0));
    }

    public XMLResult(XMLWriter xMLWriter0) {
        super(xMLWriter0);
        this.xmlWriter = xMLWriter0;
        this.setLexicalHandler(xMLWriter0);
    }

    @Override  // javax.xml.transform.sax.SAXResult
    public ContentHandler getHandler() {
        return this.xmlWriter;
    }

    @Override  // javax.xml.transform.sax.SAXResult
    public LexicalHandler getLexicalHandler() {
    }

    public XMLWriter getXMLWriter() {
        return this.xmlWriter;
    }

    public void setXMLWriter(XMLWriter xMLWriter0) {
    }
}

