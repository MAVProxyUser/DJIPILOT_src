package org.dom4j.io;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.DocumentFactory;
import org.dom4j.ElementHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

public class XPP3Reader {
    private DispatchHandler dispatchHandler;
    private DocumentFactory factory;
    private XmlPullParserFactory xppFactory;
    private XmlPullParser xppParser;

    public XPP3Reader() {
    }

    public XPP3Reader(DocumentFactory documentFactory0) {
    }

    public void addHandler(String s, ElementHandler elementHandler0) {
        this.getDispatchHandler().addHandler(s, elementHandler0);
    }

    protected Reader createReader(InputStream inputStream0) throws IOException {
    }

    protected DispatchHandler getDispatchHandler() {
        if(this.dispatchHandler == null) {
            this.dispatchHandler = new DispatchHandler();
        }
        return this.dispatchHandler;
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
        String s = file0.getAbsolutePath();
        return this.read(new BufferedReader(new FileReader(file0)), s);
    }

    public Document read(InputStream inputStream0) throws DocumentException, IOException, XmlPullParserException {
    }

    public Document read(InputStream inputStream0, String s) throws DocumentException, IOException, XmlPullParserException {
    }

    public Document read(Reader reader0) throws DocumentException, IOException, XmlPullParserException {
    }

    public Document read(Reader reader0, String s) throws DocumentException, IOException, XmlPullParserException {
        Document document0 = this.read(reader0);
        document0.setName(s);
        return document0;
    }

    public Document read(String s) throws DocumentException, IOException, XmlPullParserException {
    }

    public Document read(URL uRL0) throws DocumentException, IOException, XmlPullParserException {
    }

    public Document read(char[] arr_c) throws DocumentException, IOException, XmlPullParserException {
    }

    public void removeHandler(String s) {
    }

    public void setDefaultHandler(ElementHandler elementHandler0) {
    }

    protected void setDispatchHandler(DispatchHandler dispatchHandler0) {
    }

    public void setDocumentFactory(DocumentFactory documentFactory0) {
        this.factory = documentFactory0;
    }

    public void setXPPFactory(XmlPullParserFactory xmlPullParserFactory0) {
    }
}

