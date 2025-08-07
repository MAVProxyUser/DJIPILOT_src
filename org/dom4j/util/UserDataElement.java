package org.dom4j.util;

import org.dom4j.Element;
import org.dom4j.QName;
import org.dom4j.tree.DefaultElement;

public class UserDataElement extends DefaultElement {
    private Object data;

    public UserDataElement(String s) {
    }

    public UserDataElement(QName qName0) {
    }

    @Override  // org.dom4j.tree.DefaultElement
    public Object clone() {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public Element createElement(String s) {
        Element element0 = this.getDocumentFactory().createElement(s);
        element0.setData(this.getCopyOfUserData());
        return element0;
    }

    @Override  // org.dom4j.tree.AbstractElement
    public Element createElement(QName qName0) {
        Element element0 = this.getDocumentFactory().createElement(qName0);
        element0.setData(this.getCopyOfUserData());
        return element0;
    }

    protected Object getCopyOfUserData() {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public Object getData() {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public void setData(Object object0) {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public String toString() {
    }
}

