package org.dom4j.datatype;

import com.sun.msv.datatype.SerializationContext;
import com.sun.msv.datatype.xsd.XSDatatype;
import org.dom4j.Element;
import org.dom4j.Node;
import org.dom4j.QName;
import org.dom4j.tree.DefaultElement;
import org.relaxng.datatype.ValidationContext;

public class DatatypeElement extends DefaultElement implements SerializationContext, ValidationContext {
    private Object data;
    private XSDatatype datatype;

    public DatatypeElement(QName qName0, int v, XSDatatype xSDatatype0) {
    }

    public DatatypeElement(QName qName0, XSDatatype xSDatatype0) {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public Element addText(String s) {
        this.validate(s);
        return super.addText(s);
    }

    @Override  // org.dom4j.tree.AbstractElement
    public void childAdded(Node node0) {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public void childRemoved(Node node0) {
    }

    public String getBaseUri() {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public Object getData() {
    }

    public String getNamespacePrefix(String s) {
    }

    public XSDatatype getXSDatatype() {
    }

    public boolean isNotation(String s) {
    }

    public boolean isUnparsedEntity(String s) {
    }

    public String resolveNamespacePrefix(String s) {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public void setData(Object object0) {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public void setText(String s) {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public String toString() {
    }

    protected void validate(String s) throws IllegalArgumentException {
    }
}

