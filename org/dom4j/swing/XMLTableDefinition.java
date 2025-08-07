package org.dom4j.swing;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import org.dom4j.Document;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.dom4j.XPath;
import org.jaxen.VariableContext;

public class XMLTableDefinition implements Serializable, VariableContext {
    private XMLTableColumnDefinition[] columnArray;
    private Map columnNameIndex;
    private List columns;
    private Object rowValue;
    private XPath rowXPath;
    private VariableContext variableContext;

    public void addColumn(String s, String s1) {
    }

    public void addColumn(String s, String s1, int v) {
    }

    public void addColumn(XMLTableColumnDefinition xMLTableColumnDefinition0) {
    }

    public void addColumnWithXPathName(String s, String s1, int v) {
    }

    public void addNumberColumn(String s, String s1) {
    }

    public void addStringColumn(String s, String s1) {
    }

    public void clear() {
    }

    protected void clearCaches() {
        this.columnArray = null;
        this.columnNameIndex = null;
    }

    protected XPath createColumnXPath(String s) {
    }

    protected XPath createXPath(String s) {
        return DocumentHelper.createXPath(s);
    }

    public XMLTableColumnDefinition getColumn(int v) {
    }

    public XMLTableColumnDefinition getColumn(String s) {
    }

    public Class getColumnClass(int v) {
    }

    public int getColumnCount() {
    }

    public String getColumnName(int v) {
    }

    public XPath getColumnNameXPath(int v) {
    }

    public XPath getColumnXPath(int v) {
        return this.getColumn(v).getXPath();
    }

    public XPath getRowXPath() {
    }

    public Object getValueAt(Object object0, int v) {
    }

    public Object getVariableValue(String s, String s1, String s2) {
    }

    protected void handleException(Exception exception0) {
    }

    public static XMLTableDefinition load(Document document0) {
        return XMLTableDefinition.load(document0.getRootElement());
    }

    public static XMLTableDefinition load(Element element0) {
    }

    public void removeColumn(XMLTableColumnDefinition xMLTableColumnDefinition0) {
    }

    public void setRowExpression(String s) {
    }

    public void setRowXPath(XPath xPath0) {
    }
}

