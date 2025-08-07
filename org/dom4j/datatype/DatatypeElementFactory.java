package org.dom4j.datatype;

import com.sun.msv.datatype.xsd.XSDatatype;
import java.util.Map;
import org.dom4j.Attribute;
import org.dom4j.DocumentFactory;
import org.dom4j.Element;
import org.dom4j.QName;

public class DatatypeElementFactory extends DocumentFactory {
    private Map attributeXSDatatypes;
    private Map childrenXSDatatypes;
    private QName elementQName;

    public DatatypeElementFactory(QName qName0) {
    }

    @Override  // org.dom4j.DocumentFactory
    public Attribute createAttribute(Element element0, QName qName0, String s) {
    }

    @Override  // org.dom4j.DocumentFactory
    public Element createElement(QName qName0) {
    }

    public XSDatatype getAttributeXSDatatype(QName qName0) {
    }

    public XSDatatype getChildElementXSDatatype(QName qName0) {
    }

    public QName getQName() {
    }

    public void setAttributeXSDatatype(QName qName0, XSDatatype xSDatatype0) {
        this.attributeXSDatatypes.put(qName0, xSDatatype0);
    }

    public void setChildElementXSDatatype(QName qName0, XSDatatype xSDatatype0) {
    }
}

