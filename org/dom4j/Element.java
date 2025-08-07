package org.dom4j;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

public interface Element extends Branch {
    void add(Attribute arg1);

    void add(CDATA arg1);

    void add(Entity arg1);

    void add(Namespace arg1);

    void add(Text arg1);

    Element addAttribute(String arg1, String arg2);

    Element addAttribute(QName arg1, String arg2);

    Element addCDATA(String arg1);

    Element addComment(String arg1);

    Element addEntity(String arg1, String arg2);

    Element addNamespace(String arg1, String arg2);

    Element addProcessingInstruction(String arg1, String arg2);

    Element addProcessingInstruction(String arg1, Map arg2);

    Element addText(String arg1);

    List additionalNamespaces();

    void appendAttributes(Element arg1);

    Attribute attribute(int arg1);

    Attribute attribute(String arg1);

    Attribute attribute(QName arg1);

    int attributeCount();

    Iterator attributeIterator();

    String attributeValue(String arg1);

    String attributeValue(String arg1, String arg2);

    String attributeValue(QName arg1);

    String attributeValue(QName arg1, String arg2);

    List attributes();

    Element createCopy();

    Element createCopy(String arg1);

    Element createCopy(QName arg1);

    List declaredNamespaces();

    Element element(String arg1);

    Element element(QName arg1);

    Iterator elementIterator();

    Iterator elementIterator(String arg1);

    Iterator elementIterator(QName arg1);

    String elementText(String arg1);

    String elementText(QName arg1);

    String elementTextTrim(String arg1);

    String elementTextTrim(QName arg1);

    List elements();

    List elements(String arg1);

    List elements(QName arg1);

    Object getData();

    Namespace getNamespace();

    Namespace getNamespaceForPrefix(String arg1);

    Namespace getNamespaceForURI(String arg1);

    String getNamespacePrefix();

    String getNamespaceURI();

    List getNamespacesForURI(String arg1);

    QName getQName();

    QName getQName(String arg1);

    String getQualifiedName();

    @Override  // org.dom4j.Node
    String getStringValue();

    @Override  // org.dom4j.Node
    String getText();

    String getTextTrim();

    Node getXPathResult(int arg1);

    boolean hasMixedContent();

    boolean isRootElement();

    boolean isTextOnly();

    boolean remove(Attribute arg1);

    boolean remove(CDATA arg1);

    boolean remove(Entity arg1);

    boolean remove(Namespace arg1);

    boolean remove(Text arg1);

    void setAttributeValue(String arg1, String arg2);

    void setAttributeValue(QName arg1, String arg2);

    void setAttributes(List arg1);

    void setData(Object arg1);

    void setQName(QName arg1);
}

