package org.dom4j.bean;

import java.util.List;
import org.dom4j.Attribute;
import org.dom4j.DocumentFactory;
import org.dom4j.Element;
import org.dom4j.Namespace;
import org.dom4j.QName;
import org.dom4j.tree.DefaultElement;
import org.dom4j.tree.NamespaceStack;
import org.xml.sax.Attributes;

public class BeanElement extends DefaultElement {
    private static final DocumentFactory DOCUMENT_FACTORY;
    private Object bean;

    static {
    }

    public BeanElement(String s, Object object0) {
    }

    public BeanElement(String s, Namespace namespace0, Object object0) {
    }

    public BeanElement(QName qName0) {
    }

    public BeanElement(QName qName0, Object object0) {
        super(qName0);
        this.bean = object0;
    }

    @Override  // org.dom4j.tree.AbstractElement
    public Element addAttribute(String s, String s1) {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public Element addAttribute(QName qName0, String s) {
    }

    @Override  // org.dom4j.tree.DefaultElement
    public Attribute attribute(String s) {
    }

    @Override  // org.dom4j.tree.DefaultElement
    public Attribute attribute(QName qName0) {
        return this.attribute(qName0);
    }

    public BeanAttribute attribute(String s) {
        return this.getBeanAttributeList().attribute(s);
    }

    public BeanAttribute attribute(QName qName0) {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public List createAttributeList() {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public List createAttributeList(int v) {
    }

    protected BeanAttributeList getBeanAttributeList() {
        return (BeanAttributeList)this.attributeList();
    }

    @Override  // org.dom4j.tree.AbstractElement
    public Object getData() {
    }

    @Override  // org.dom4j.tree.DefaultElement
    public DocumentFactory getDocumentFactory() {
    }

    @Override  // org.dom4j.tree.DefaultElement
    public void setAttributes(List list0) {
        throw new UnsupportedOperationException("Not implemented yet.");
    }

    @Override  // org.dom4j.tree.AbstractElement
    public void setAttributes(Attributes attributes0, NamespaceStack namespaceStack0, boolean z) {
        int v;
        String s = attributes0.getValue("class");
        if(s == null) {
            super.setAttributes(attributes0, namespaceStack0, z);
        }
        else {
            try {
                this.setData(Class.forName(s, true, BeanElement.class.getClassLoader()).newInstance());
                v = 0;
                while(true) {
                label_4:
                    if(v >= attributes0.getLength()) {
                        return;
                    }
                    String s1 = attributes0.getLocalName(v);
                    if(!"class".equalsIgnoreCase(s1)) {
                        this.addAttribute(s1, attributes0.getValue(v));
                    }
                    break;
                }
            }
            catch(Exception exception0) {
                ((BeanDocumentFactory)this.getDocumentFactory()).handleException(exception0);
                return;
            }
            ++v;
            goto label_4;
        }
    }

    @Override  // org.dom4j.tree.AbstractElement
    public void setData(Object object0) {
    }
}

