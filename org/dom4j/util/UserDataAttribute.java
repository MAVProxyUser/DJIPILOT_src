package org.dom4j.util;

import org.dom4j.QName;
import org.dom4j.tree.DefaultAttribute;

public class UserDataAttribute extends DefaultAttribute {
    private Object data;

    public UserDataAttribute(QName qName0) {
        super(qName0);
    }

    public UserDataAttribute(QName qName0, String s) {
    }

    @Override  // org.dom4j.tree.AbstractAttribute
    public Object getData() {
    }

    @Override  // org.dom4j.tree.AbstractAttribute
    public void setData(Object object0) {
    }
}

