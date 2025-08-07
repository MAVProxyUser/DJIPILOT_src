package org.dom4j.xpp;

import org.dom4j.Attribute;
import org.dom4j.DocumentFactory;
import org.dom4j.Element;
import org.gjt.xpp.XmlPullParserException;
import org.gjt.xpp.XmlStartTag;

public class ProxyXmlStartTag implements XmlStartTag {
    private Element element;
    private DocumentFactory factory;

    public ProxyXmlStartTag() {
    }

    public ProxyXmlStartTag(Element element0) {
    }

    public void addAttribute(String s, String s1, String s2, String s3) throws XmlPullParserException {
    }

    public void addAttribute(String s, String s1, String s2, String s3, boolean z) throws XmlPullParserException {
    }

    public void ensureAttributesCapacity(int v) throws XmlPullParserException {
    }

    public int getAttributeCount() {
    }

    public String getAttributeLocalName(int v) {
        Element element0 = this.element;
        if(element0 != null) {
            Attribute attribute0 = element0.attribute(v);
            return attribute0 == null ? null : attribute0.getName();
        }
        return null;
    }

    public String getAttributeNamespaceUri(int v) {
    }

    public String getAttributePrefix(int v) {
    }

    public String getAttributeRawName(int v) {
    }

    public String getAttributeValue(int v) {
    }

    public String getAttributeValueFromName(String s, String s1) {
    }

    public String getAttributeValueFromRawName(String s) {
    }

    public DocumentFactory getDocumentFactory() {
    }

    public Element getElement() {
    }

    public String getLocalName() {
    }

    public String getNamespaceUri() {
        return this.element.getNamespaceURI();
    }

    public String getPrefix() {
    }

    public String getRawName() {
    }

    public boolean isAttributeNamespaceDeclaration(int v) {
    }

    public void modifyTag(String s, String s1, String s2) {
        this.element = this.factory.createElement(s2, s);
    }

    public void removeAtttributes() throws XmlPullParserException {
    }

    public void resetStartTag() {
    }

    public void resetTag() {
    }

    public void setDocumentFactory(DocumentFactory documentFactory0) {
    }
}

