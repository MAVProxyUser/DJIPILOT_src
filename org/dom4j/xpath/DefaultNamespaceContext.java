package org.dom4j.xpath;

import java.io.Serializable;
import org.dom4j.Document;
import org.dom4j.Element;
import org.dom4j.Namespace;
import org.dom4j.Node;
import org.jaxen.NamespaceContext;

public class DefaultNamespaceContext implements Serializable, NamespaceContext {
    private final Element element;

    public DefaultNamespaceContext(Element element0) {
        this.element = element0;
    }

    public static DefaultNamespaceContext create(Object object0) {
        Element element0;
        if((object0 instanceof Element)) {
            element0 = (Element)object0;
            return element0 == null ? null : new DefaultNamespaceContext(element0);
        }
        if((object0 instanceof Document)) {
            element0 = ((Document)object0).getRootElement();
            return element0 == null ? null : new DefaultNamespaceContext(element0);
        }
        element0 = (object0 instanceof Node) ? ((Node)object0).getParent() : null;
        return element0 == null ? null : new DefaultNamespaceContext(element0);
    }

    public String translateNamespacePrefixToUri(String s) {
        if(s != null && s.length() > 0) {
            Namespace namespace0 = this.element.getNamespaceForPrefix(s);
            return namespace0 == null ? null : namespace0.getURI();
        }
        return null;
    }
}

