package org.dom4j;

public interface Attribute extends Node {
    Object getData();

    Namespace getNamespace();

    String getNamespacePrefix();

    String getNamespaceURI();

    QName getQName();

    String getQualifiedName();

    String getValue();

    void setData(Object arg1);

    void setNamespace(Namespace arg1);

    void setValue(String arg1);
}

