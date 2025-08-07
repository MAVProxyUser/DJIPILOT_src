package org.dom4j.io;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.DocumentFactory;
import org.dom4j.ElementHandler;
import org.gjt.xpp.XmlPullParser;
import org.gjt.xpp.XmlPullParserException;
import org.gjt.xpp.XmlPullParserFactory;

public class XPPReader {
    private DispatchHandler dispatchHandler;
    private DocumentFactory factory;
    private XmlPullParserFactory xppFactory;
    private XmlPullParser xppParser;

    public XPPReader() {
    }

    public XPPReader(DocumentFactory documentFactory0) {
    }

    public void addHandler(String s, ElementHandler elementHandler0) {
    }

    protected Reader createReader(InputStream inputStream0) throws IOException {
    }

    protected DispatchHandler getDispatchHandler() {
    }

    public DocumentFactory getDocumentFactory() {
    }

    public XmlPullParserFactory getXPPFactory() throws XmlPullParserException {
    }

    public XmlPullParser getXPPParser() throws XmlPullParserException {
    }

    protected Document parseDocument() throws DocumentException, IOException, XmlPullParserException {
    }

    public Document read(File file0) throws DocumentException, IOException, XmlPullParserException {
    }

    public Document read(InputStream inputStream0) throws DocumentException, IOException, XmlPullParserException {
        return this.read(this.createReader(inputStream0));
    }

    public Document read(InputStream inputStream0, String s) throws DocumentException, IOException, XmlPullParserException {
        return this.read(this.createReader(inputStream0), s);
    }

    public Document read(Reader reader0) throws DocumentException, IOException, XmlPullParserException {
    }

    public Document read(Reader reader0, String s) throws DocumentException, IOException, XmlPullParserException {
    }

    public Document read(String s) throws DocumentException, IOException, XmlPullParserException {
    }

    public Document read(URL uRL0) throws DocumentException, IOException, XmlPullParserException {
    }

    public Document read(char[] arr_c) throws DocumentException, IOException, XmlPullParserException {
    }

    public void removeHandler(String s) {
        this.getDispatchHandler().removeHandler(s);
    }

    public void setDefaultHandler(ElementHandler elementHandler0) {
    }

    protected void setDispatchHandler(DispatchHandler dispatchHandler0) {
    }

    public void setDocumentFactory(DocumentFactory documentFactory0) {
    }

    public void setXPPFactory(XmlPullParserFactory xmlPullParserFactory0) {
    }
}

