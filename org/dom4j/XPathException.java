package org.dom4j;

public class XPathException extends RuntimeException {
    private String xpath;

    public XPathException(String s) {
    }

    public XPathException(String s, Exception exception0) {
        super("Exception occurred evaluting XPath: " + s + ". Exception: " + exception0.getMessage());
        this.xpath = s;
    }

    public XPathException(String s, String s1) {
    }

    public String getXPath() {
        return this.xpath;
    }
}

