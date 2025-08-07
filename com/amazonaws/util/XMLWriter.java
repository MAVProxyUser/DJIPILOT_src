package com.amazonaws.util;

import java.io.Writer;
import java.util.Date;
import java.util.Stack;

public class XMLWriter {
    private static final String PROLOG;
    private Stack elementStack;
    private boolean rootElement;
    private final Writer writer;
    private final String xmlns;

    public XMLWriter(Writer writer0) {
    }

    public XMLWriter(Writer writer0, String s) {
    }

    private void append(String s) {
    }

    public XMLWriter endElement() {
    }

    private String escapeXMLEntities(String s) {
        if(s.contains("&")) {
            s = s.replace("&quot;", "\"").replace("&apos;", "\'").replace("&lt;", "<").replace("&gt;", ">").replace("&amp;", "&");
        }
        return s.replace("&", "&amp;").replace("\"", "&quot;").replace("\'", "&apos;").replace("<", "&lt;").replace(">", "&gt;");
    }

    public XMLWriter startElement(String s) {
    }

    public XMLWriter value(Object object0) {
    }

    public XMLWriter value(String s) {
    }

    public XMLWriter value(Date date0) {
        this.append(this.escapeXMLEntities(StringUtils.fromDate(date0)));
        return this;
    }
}

