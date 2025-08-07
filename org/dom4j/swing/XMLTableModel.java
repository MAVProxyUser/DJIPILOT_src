package org.dom4j.swing;

import java.util.List;
import javax.swing.table.AbstractTableModel;
import org.dom4j.Document;
import org.dom4j.Element;
import org.dom4j.XPath;

public class XMLTableModel extends AbstractTableModel {
    private XMLTableDefinition definition;
    private List rows;
    private Object source;

    public XMLTableModel(Document document0, Object object0) {
    }

    public XMLTableModel(Element element0, Object object0) {
    }

    public XMLTableModel(XMLTableDefinition xMLTableDefinition0, Object object0) {
    }

    public Class getColumnClass(int v) {
    }

    public int getColumnCount() {
    }

    public String getColumnName(int v) {
        XPath xPath0 = this.definition.getColumnNameXPath(v);
        if(xPath0 != null) {
            System.out.println("Evaluating column xpath: " + xPath0 + " value: " + xPath0.valueOf(this.source));
            return xPath0.valueOf(this.source);
        }
        return this.definition.getColumnName(v);
    }

    public XMLTableDefinition getDefinition() {
        return this.definition;
    }

    public int getRowCount() {
    }

    public Object getRowValue(int v) {
        return this.getRows().get(v);
    }

    public List getRows() {
    }

    public Object getSource() {
    }

    public Object getValueAt(int v, int v1) {
    }

    protected void handleException(Exception exception0) {
    }

    public void setDefinition(XMLTableDefinition xMLTableDefinition0) {
    }

    public void setSource(Object object0) {
    }
}

