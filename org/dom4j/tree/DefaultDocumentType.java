package org.dom4j.tree;

import java.util.List;

public class DefaultDocumentType extends AbstractDocumentType {
    protected String elementName;
    private List externalDeclarations;
    private List internalDeclarations;
    private String publicID;
    private String systemID;

    public DefaultDocumentType() {
    }

    public DefaultDocumentType(String s, String s1) {
    }

    public DefaultDocumentType(String s, String s1, String s2) {
    }

    @Override  // org.dom4j.DocumentType
    public String getElementName() {
    }

    @Override  // org.dom4j.DocumentType
    public List getExternalDeclarations() {
    }

    @Override  // org.dom4j.DocumentType
    public List getInternalDeclarations() {
    }

    @Override  // org.dom4j.DocumentType
    public String getPublicID() {
    }

    @Override  // org.dom4j.DocumentType
    public String getSystemID() {
    }

    @Override  // org.dom4j.DocumentType
    public void setElementName(String s) {
    }

    @Override  // org.dom4j.DocumentType
    public void setExternalDeclarations(List list0) {
        this.externalDeclarations = list0;
    }

    @Override  // org.dom4j.DocumentType
    public void setInternalDeclarations(List list0) {
    }

    @Override  // org.dom4j.DocumentType
    public void setPublicID(String s) {
    }

    @Override  // org.dom4j.DocumentType
    public void setSystemID(String s) {
        this.systemID = s;
    }
}

