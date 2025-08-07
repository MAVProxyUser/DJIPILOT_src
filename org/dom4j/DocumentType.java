package org.dom4j;

import java.util.List;

public interface DocumentType extends Node {
    String getElementName();

    List getExternalDeclarations();

    List getInternalDeclarations();

    String getPublicID();

    String getSystemID();

    void setElementName(String arg1);

    void setExternalDeclarations(List arg1);

    void setInternalDeclarations(List arg1);

    void setPublicID(String arg1);

    void setSystemID(String arg1);
}

