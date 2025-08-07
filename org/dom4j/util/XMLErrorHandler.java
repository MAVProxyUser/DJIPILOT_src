package org.dom4j.util;

import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.dom4j.QName;
import org.xml.sax.ErrorHandler;
import org.xml.sax.SAXParseException;

public class XMLErrorHandler implements ErrorHandler {
    protected static final QName ERROR_QNAME;
    protected static final QName FATALERROR_QNAME;
    protected static final QName WARNING_QNAME;
    private QName errorQName;
    private Element errors;
    private QName fatalErrorQName;
    private QName warningQName;

    static {
    }

    public XMLErrorHandler() {
        this.errorQName = XMLErrorHandler.ERROR_QNAME;
        this.fatalErrorQName = XMLErrorHandler.FATALERROR_QNAME;
        this.warningQName = XMLErrorHandler.WARNING_QNAME;
        this.errors = DocumentHelper.createElement("errors");
    }

    public XMLErrorHandler(Element element0) {
    }

    protected void addException(Element element0, SAXParseException sAXParseException0) {
    }

    @Override  // org.xml.sax.ErrorHandler
    public void error(SAXParseException sAXParseException0) {
    }

    @Override  // org.xml.sax.ErrorHandler
    public void fatalError(SAXParseException sAXParseException0) {
    }

    public QName getErrorQName() {
        return this.errorQName;
    }

    public Element getErrors() {
    }

    public QName getFatalErrorQName() {
    }

    public QName getWarningQName() {
    }

    public void setErrorQName(QName qName0) {
    }

    public void setErrors(Element element0) {
    }

    public void setFatalErrorQName(QName qName0) {
        this.fatalErrorQName = qName0;
    }

    public void setWarningQName(QName qName0) {
    }

    @Override  // org.xml.sax.ErrorHandler
    public void warning(SAXParseException sAXParseException0) {
    }
}

