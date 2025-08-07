package org.dom4j.datatype;

import com.sun.msv.datatype.xsd.XSDatatype;
import java.util.Iterator;
import java.util.Map;
import org.dom4j.Document;
import org.dom4j.DocumentFactory;
import org.dom4j.Element;
import org.dom4j.Namespace;
import org.dom4j.QName;

public class SchemaParser {
    private static final QName XSD_ALL;
    private static final QName XSD_ATTRIBUTE;
    private static final QName XSD_CHOICE;
    private static final QName XSD_COMPLEXTYPE;
    private static final QName XSD_ELEMENT;
    private static final QName XSD_INCLUDE;
    private static final Namespace XSD_NAMESPACE;
    private static final QName XSD_RESTRICTION;
    private static final QName XSD_SEQUENCE;
    private static final QName XSD_SIMPLETYPE;
    private Map dataTypeCache;
    private DatatypeDocumentFactory documentFactory;
    private NamedTypeResolver namedTypeResolver;
    private Namespace targetNamespace;

    static {
    }

    public SchemaParser() {
    }

    public SchemaParser(DatatypeDocumentFactory datatypeDocumentFactory0) {
    }

    public void build(Document document0) {
    }

    public void build(Document document0, Namespace namespace0) {
        this.targetNamespace = namespace0;
        this.internalBuild(document0);
    }

    private XSDatatype dataTypeForXsdAttribute(Element element0) {
    }

    private XSDatatype deriveSimpleType(XSDatatype xSDatatype0, Element element0) {
    }

    private DatatypeElementFactory getDatatypeElementFactory(QName qName0) {
        DatatypeElementFactory datatypeElementFactory0 = this.documentFactory.getElementFactory(qName0);
        if(datatypeElementFactory0 == null) {
            datatypeElementFactory0 = new DatatypeElementFactory(qName0);
            qName0.setDocumentFactory(datatypeElementFactory0);
        }
        return datatypeElementFactory0;
    }

    private QName getQName(String s) {
    }

    private XSDatatype getTypeByName(String s) {
    }

    private void internalBuild(Document document0) {
    }

    private XSDatatype loadXSDatatypeFromSimpleType(Element element0) {
    }

    private void onChildElements(Element element0, DatatypeElementFactory datatypeElementFactory0) {
    }

    private void onDatatypeAttribute(Element element0, DatatypeElementFactory datatypeElementFactory0, Element element1) {
    }

    private void onDatatypeElement(Element element0, DocumentFactory documentFactory0) {
        DatatypeElementFactory datatypeElementFactory0;
        String s = element0.attributeValue("name");
        String s1 = element0.attributeValue("type");
        QName qName0 = null;
        if(s == null) {
            datatypeElementFactory0 = null;
        }
        else {
            qName0 = this.getQName(s);
            datatypeElementFactory0 = this.getDatatypeElementFactory(qName0);
        }
        if(s1 != null) {
            XSDatatype xSDatatype0 = this.getTypeByName(s1);
            if(xSDatatype0 != null && datatypeElementFactory0 != null) {
                datatypeElementFactory0.setChildElementXSDatatype(qName0, xSDatatype0);
                return;
            }
            QName qName1 = this.getQName(s1);
            this.namedTypeResolver.registerTypedElement(element0, qName1, documentFactory0);
            return;
        }
        Element element1 = element0.element(SchemaParser.XSD_SIMPLETYPE);
        if(element1 != null) {
            XSDatatype xSDatatype1 = this.loadXSDatatypeFromSimpleType(element1);
            if(xSDatatype1 != null && datatypeElementFactory0 != null) {
                datatypeElementFactory0.setChildElementXSDatatype(qName0, xSDatatype1);
            }
        }
        Element element2 = element0.element(SchemaParser.XSD_COMPLEXTYPE);
        if(element2 != null && datatypeElementFactory0 != null) {
            this.onSchemaComplexType(element2, datatypeElementFactory0);
        }
        if(datatypeElementFactory0 != null) {
            Iterator iterator0 = element0.elementIterator(SchemaParser.XSD_ATTRIBUTE);
            if(iterator0.hasNext()) {
                do {
                label_27:
                    Object object0 = iterator0.next();
                    this.onDatatypeAttribute(element0, datatypeElementFactory0, ((Element)object0));
                    if(iterator0.hasNext()) {
                        goto label_27;
                    }
                    return;
                }
                while(true);
            }
        }
    }

    private void onNamedSchemaComplexType(Element element0) {
    }

    private void onNamedSchemaSimpleType(Element element0) {
    }

    private void onSchemaComplexType(Element element0, DatatypeElementFactory datatypeElementFactory0) {
    }

    private void onSchemaError(String s) {
    }
}

