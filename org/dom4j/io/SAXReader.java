package org.dom4j.io;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.Reader;
import java.io.Serializable;
import java.net.URL;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.DocumentFactory;
import org.dom4j.ElementHandler;
import org.xml.sax.EntityResolver;
import org.xml.sax.ErrorHandler;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLFilter;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.DefaultHandler;
import org.xml.sax.helpers.XMLReaderFactory;

public class SAXReader {
    public static class SAXEntityResolver implements Serializable, EntityResolver {
        protected String uriPrefix;

        public SAXEntityResolver(String s) {
        }

        @Override  // org.xml.sax.EntityResolver
        public InputSource resolveEntity(String s, String s1) {
        }
    }

    private static final String SAX_DECL_HANDLER;
    private static final String SAX_LEXICALHANDLER;
    private static final String SAX_LEXICAL_HANDLER;
    private static final String SAX_STRING_INTERNING;
    private DispatchHandler dispatchHandler;
    private String encoding;
    private EntityResolver entityResolver;
    private ErrorHandler errorHandler;
    private DocumentFactory factory;
    private boolean ignoreComments;
    private boolean includeExternalDTDDeclarations;
    private boolean includeInternalDTDDeclarations;
    private boolean mergeAdjacentText;
    private boolean stringInternEnabled;
    private boolean stripWhitespaceText;
    private boolean validating;
    private XMLFilter xmlFilter;
    private XMLReader xmlReader;

    public SAXReader() {
    }

    public SAXReader(String s) throws SAXException {
    }

    public SAXReader(String s, boolean z) throws SAXException {
        this.stringInternEnabled = true;
        this.includeInternalDTDDeclarations = false;
        this.includeExternalDTDDeclarations = false;
        this.mergeAdjacentText = false;
        this.stripWhitespaceText = false;
        this.ignoreComments = false;
        this.encoding = null;
        if(s != null) {
            this.xmlReader = XMLReaderFactory.createXMLReader(s);
        }
        this.validating = z;
    }

    public SAXReader(DocumentFactory documentFactory0) {
    }

    public SAXReader(DocumentFactory documentFactory0, boolean z) {
        this.stringInternEnabled = true;
        this.includeInternalDTDDeclarations = false;
        this.includeExternalDTDDeclarations = false;
        this.mergeAdjacentText = false;
        this.stripWhitespaceText = false;
        this.ignoreComments = false;
        this.encoding = null;
        this.factory = documentFactory0;
        this.validating = z;
    }

    public SAXReader(XMLReader xMLReader0) {
    }

    public SAXReader(XMLReader xMLReader0, boolean z) {
    }

    public SAXReader(boolean z) {
    }

    public void addHandler(String s, ElementHandler elementHandler0) {
        this.getDispatchHandler().addHandler(s, elementHandler0);
    }

    protected void configureReader(XMLReader xMLReader0, DefaultHandler defaultHandler0) throws DocumentException {
        SAXHelper.setParserProperty(xMLReader0, "http://xml.org/sax/handlers/LexicalHandler", defaultHandler0);
        SAXHelper.setParserProperty(xMLReader0, "http://xml.org/sax/properties/lexical-handler", defaultHandler0);
        if((this.includeInternalDTDDeclarations) || (this.includeExternalDTDDeclarations)) {
            SAXHelper.setParserProperty(xMLReader0, "http://xml.org/sax/properties/declaration-handler", defaultHandler0);
        }
        SAXHelper.setParserFeature(xMLReader0, "http://xml.org/sax/features/string-interning", this.isStringInternEnabled());
        try {
            xMLReader0.setFeature("http://xml.org/sax/features/validation", this.isValidating());
            if(this.errorHandler != null) {
                xMLReader0.setErrorHandler(this.errorHandler);
                return;
            }
            xMLReader0.setErrorHandler(defaultHandler0);
            return;
        }
        catch(Exception exception0) {
            if(!this.isValidating()) {
                return;
            }
            throw new DocumentException("Validation not supported for XMLReader: " + xMLReader0, exception0);
        }
    }

    protected SAXContentHandler createContentHandler(XMLReader xMLReader0) {
    }

    protected EntityResolver createDefaultEntityResolver(String s) {
    }

    protected XMLReader createXMLReader() throws SAXException {
    }

    protected DispatchHandler getDispatchHandler() {
    }

    public DocumentFactory getDocumentFactory() {
        if(this.factory == null) {
            this.factory = DocumentFactory.getInstance();
        }
        return this.factory;
    }

    public String getEncoding() {
        return this.encoding;
    }

    public EntityResolver getEntityResolver() {
    }

    public ErrorHandler getErrorHandler() {
        return this.errorHandler;
    }

    public XMLFilter getXMLFilter() {
        return this.xmlFilter;
    }

    public XMLReader getXMLReader() throws SAXException {
    }

    protected XMLReader installXMLFilter(XMLReader xMLReader0) {
    }

    public boolean isIgnoreComments() {
    }

    public boolean isIncludeExternalDTDDeclarations() {
        return this.includeExternalDTDDeclarations;
    }

    public boolean isIncludeInternalDTDDeclarations() {
    }

    public boolean isMergeAdjacentText() {
        return this.mergeAdjacentText;
    }

    public boolean isStringInternEnabled() {
    }

    public boolean isStripWhitespaceText() {
    }

    public boolean isValidating() {
        return this.validating;
    }

    public Document read(File file0) throws DocumentException {
        try {
            InputSource inputSource0 = new InputSource(new FileInputStream(file0));
            if(this.encoding != null) {
                inputSource0.setEncoding(this.encoding);
            }
            String s = file0.getAbsolutePath();
            if(s != null) {
                StringBuffer stringBuffer0 = new StringBuffer("file://");
                if(!s.startsWith(File.separator)) {
                    stringBuffer0.append("/");
                }
                stringBuffer0.append(s.replace('\\', '/'));
                inputSource0.setSystemId(stringBuffer0.toString());
            }
            return this.read(inputSource0);
        }
        catch(FileNotFoundException fileNotFoundException0) {
            throw new DocumentException(fileNotFoundException0.getMessage(), fileNotFoundException0);
        }
    }

    public Document read(InputStream inputStream0) throws DocumentException {
    }

    public Document read(InputStream inputStream0, String s) throws DocumentException {
    }

    public Document read(Reader reader0) throws DocumentException {
    }

    public Document read(Reader reader0, String s) throws DocumentException {
    }

    public Document read(String s) throws DocumentException {
    }

    public Document read(URL uRL0) throws DocumentException {
        InputSource inputSource0 = new InputSource(uRL0.toExternalForm());
        String s = this.encoding;
        if(s != null) {
            inputSource0.setEncoding(s);
        }
        return this.read(inputSource0);
    }

    public Document read(InputSource inputSource0) throws DocumentException {
    }

    public void removeHandler(String s) {
    }

    public void resetHandlers() {
    }

    public void setDefaultHandler(ElementHandler elementHandler0) {
        this.getDispatchHandler().setDefaultHandler(elementHandler0);
    }

    protected void setDispatchHandler(DispatchHandler dispatchHandler0) {
    }

    public void setDocumentFactory(DocumentFactory documentFactory0) {
    }

    public void setEncoding(String s) {
        this.encoding = s;
    }

    public void setEntityResolver(EntityResolver entityResolver0) {
        this.entityResolver = entityResolver0;
    }

    public void setErrorHandler(ErrorHandler errorHandler0) {
    }

    public void setFeature(String s, boolean z) throws SAXException {
    }

    public void setIgnoreComments(boolean z) {
    }

    public void setIncludeExternalDTDDeclarations(boolean z) {
    }

    public void setIncludeInternalDTDDeclarations(boolean z) {
    }

    public void setMergeAdjacentText(boolean z) {
    }

    public void setProperty(String s, Object object0) throws SAXException {
    }

    public void setStringInternEnabled(boolean z) {
    }

    public void setStripWhitespaceText(boolean z) {
    }

    public void setValidation(boolean z) {
    }

    public void setXMLFilter(XMLFilter xMLFilter0) {
    }

    public void setXMLReader(XMLReader xMLReader0) {
        this.xmlReader = xMLReader0;
    }

    public void setXMLReaderClassName(String s) throws SAXException {
    }
}

