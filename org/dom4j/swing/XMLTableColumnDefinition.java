package org.dom4j.swing;

import java.io.Serializable;
import org.dom4j.XPath;

public class XMLTableColumnDefinition implements Serializable {
    public static final int NODE_TYPE;
    public static final int NUMBER_TYPE;
    public static final int OBJECT_TYPE;
    public static final int STRING_TYPE;
    private XPath columnNameXPath;
    private String name;
    private int type;
    private XPath xpath;

    public XMLTableColumnDefinition() {
    }

    public XMLTableColumnDefinition(String s, String s1, int v) {
    }

    public XMLTableColumnDefinition(String s, XPath xPath0, int v) {
    }

    public XMLTableColumnDefinition(XPath xPath0, XPath xPath1, int v) {
    }

    protected XPath createXPath(String s) {
    }

    public Class getColumnClass() {
    }

    public XPath getColumnNameXPath() {
    }

    public String getName() {
    }

    public int getType() {
    }

    public Object getValue(Object object0) {
        switch(this.type) {
            case 1: {
                return this.xpath.valueOf(object0);
            }
            case 2: {
                return this.xpath.numberValueOf(object0);
            }
            case 3: {
                return this.xpath.selectSingleNode(object0);
            }
            default: {
                return this.xpath.evaluate(object0);
            }
        }
    }

    public XPath getXPath() {
        return this.xpath;
    }

    protected void handleException(Exception exception0) {
    }

    public static int parseType(String s) {
    }

    public void setColumnNameXPath(XPath xPath0) {
    }

    public void setName(String s) {
    }

    public void setType(int v) {
    }

    public void setXPath(XPath xPath0) {
    }
}

