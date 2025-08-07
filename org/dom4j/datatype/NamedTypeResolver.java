package org.dom4j.datatype;

import com.sun.msv.datatype.xsd.XSDatatype;
import java.util.Map;
import org.dom4j.DocumentFactory;
import org.dom4j.Element;
import org.dom4j.QName;

class NamedTypeResolver {
    protected Map complexTypeMap;
    protected DocumentFactory documentFactory;
    protected Map elementFactoryMap;
    protected Map simpleTypeMap;
    protected Map typedElementMap;

    NamedTypeResolver(DocumentFactory documentFactory0) {
    }

    private QName getQName(String s) {
    }

    private QName getQNameOfSchemaElement(Element element0) {
    }

    void registerComplexType(QName qName0, DocumentFactory documentFactory0) {
        this.complexTypeMap.put(qName0, documentFactory0);
    }

    void registerSimpleType(QName qName0, XSDatatype xSDatatype0) {
    }

    void registerTypedElement(Element element0, QName qName0, DocumentFactory documentFactory0) {
        this.typedElementMap.put(element0, qName0);
        this.elementFactoryMap.put(element0, documentFactory0);
    }

    void resolveElementTypes() {
    }

    void resolveNamedTypes() {
    }
}

