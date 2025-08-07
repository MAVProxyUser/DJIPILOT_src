package org.dom4j.datatype;

import org.dom4j.Attribute;
import org.dom4j.Document;
import org.dom4j.DocumentFactory;
import org.dom4j.Element;
import org.dom4j.Namespace;
import org.dom4j.QName;
import org.dom4j.io.SAXReader;

public class DatatypeDocumentFactory extends DocumentFactory {
    private static final boolean DO_INTERN_QNAME;
    private static final Namespace XSI_NAMESPACE;
    private static final QName XSI_NO_SCHEMA_LOCATION;
    private static final QName XSI_SCHEMA_LOCATION;
    private boolean autoLoadSchema;
    private SchemaParser schemaBuilder;
    protected static transient DatatypeDocumentFactory singleton;
    private SAXReader xmlSchemaReader;

    static {
    }

    public DatatypeDocumentFactory() {
        this.xmlSchemaReader = new SAXReader();
        this.autoLoadSchema = true;
        this.schemaBuilder = new SchemaParser(this);
    }

    @Override  // org.dom4j.DocumentFactory
    public Attribute createAttribute(Element element0, QName qName0, String s) {
    }

    public DatatypeElementFactory getElementFactory(QName qName0) {
    }

    @Override  // org.dom4j.DocumentFactory
    public static DocumentFactory getInstance() {
    }

    public void loadSchema(Document document0) {
    }

    protected void loadSchema(Document document0, String s) {
    }

    protected void loadSchema(Document document0, String s, Namespace namespace0) {
    }

    public void loadSchema(Document document0, Namespace namespace0) {
    }
}

