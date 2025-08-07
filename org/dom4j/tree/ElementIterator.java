package org.dom4j.tree;

import java.util.Iterator;
import org.dom4j.Element;
import org.dom4j.Node;

public class ElementIterator extends FilterIterator {
    public ElementIterator(Iterator iterator0) {
    }

    @Override  // org.dom4j.tree.FilterIterator
    protected boolean matches(Object object0) {
    }

    protected boolean matches(Node node0) {
        return node0 instanceof Element;
    }
}

