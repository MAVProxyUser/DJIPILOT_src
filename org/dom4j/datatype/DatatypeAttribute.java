package org.dom4j.datatype;

import com.sun.msv.datatype.SerializationContext;
import com.sun.msv.datatype.xsd.XSDatatype;
import org.dom4j.Element;
import org.dom4j.QName;
import org.dom4j.tree.AbstractAttribute;
import org.relaxng.datatype.ValidationContext;

public class DatatypeAttribute extends AbstractAttribute implements SerializationContext, ValidationContext {
    private Object data;
    private XSDatatype datatype;
    private Element parent;
    private QName qname;
    private String text;

    public DatatypeAttribute(QName qName0, XSDatatype xSDatatype0) {
    }

    public DatatypeAttribute(QName qName0, XSDatatype xSDatatype0, String s) {
    }

    protected Object convertToValue(String s) {
    }

    public String getBaseUri() {
    }

    @Override  // org.dom4j.tree.AbstractAttribute
    public Object getData() {
    }

    public String getNamespacePrefix(String s) {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public Element getParent() {
    }

    @Override  // org.dom4j.Attribute
    public QName getQName() {
    }

    @Override  // org.dom4j.Attribute
    public String getValue() {
    }

    public XSDatatype getXSDatatype() {
    }

    public boolean isNotation(String s) {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public boolean isReadOnly() {
    }

    public boolean isUnparsedEntity(String s) {
        return true;
    }

    public String resolveNamespacePrefix(String s) {
    }

    @Override  // org.dom4j.tree.AbstractAttribute
    public void setData(Object object0) {
        String s = this.datatype.convertToLexicalValue(object0, this);
        this.validate(s);
        this.text = s;
        this.data = object0;
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public void setParent(Element element0) {
    }

    @Override  // org.dom4j.tree.AbstractAttribute
    public void setValue(String s) {
        this.validate(s);
        this.text = s;
        this.data = this.convertToValue(s);
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public boolean supportsParent() {
    }

    @Override  // org.dom4j.tree.AbstractAttribute
    public String toString() {
    }

    protected void validate(String s) throws IllegalArgumentException {
    }
}

