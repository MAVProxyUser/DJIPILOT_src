package org.dom4j.tree;

import java.util.Iterator;
import org.dom4j.Node;
import org.dom4j.QName;

public class ElementQNameIterator extends FilterIterator {
    private QName qName;

    public ElementQNameIterator(Iterator iterator0, QName qName0) {
        super(iterator0);
        this.qName = qName0;
    }

    @Override  // org.dom4j.tree.FilterIterator
    protected boolean matches(Object object0) {
        return this.matches(((Node)object0));
    }

    protected boolean matches(Node node0) {
    }
}

