package org.dom4j.util;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.dom4j.Attribute;
import org.dom4j.Element;
import org.dom4j.Node;
import org.dom4j.QName;
import org.dom4j.tree.DefaultElement;

public class IndexedElement extends DefaultElement {
    private Map attributeIndex;
    private Map elementIndex;

    public IndexedElement(String s) {
        super(s);
    }

    public IndexedElement(QName qName0) {
        super(qName0);
    }

    public IndexedElement(QName qName0, int v) {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public void addNode(Node node0) {
    }

    protected void addToAttributeIndex(Object object0, Attribute attribute0) {
    }

    protected void addToAttributeIndex(Attribute attribute0) {
    }

    protected void addToElementIndex(Object object0, Element element0) {
    }

    protected void addToElementIndex(Element element0) {
    }

    protected Element asElement(Object object0) {
    }

    protected Iterator asElementIterator(Object object0) {
        return this.asElementList(object0).iterator();
    }

    protected List asElementList(Object object0) {
    }

    @Override  // org.dom4j.tree.DefaultElement
    public Attribute attribute(String s) {
        return (Attribute)this.attributeIndex().get(s);
    }

    @Override  // org.dom4j.tree.DefaultElement
    public Attribute attribute(QName qName0) {
        return (Attribute)this.attributeIndex().get(qName0);
    }

    protected Map attributeIndex() {
    }

    protected Map createAttributeIndex() {
    }

    protected Map createElementIndex() {
    }

    protected Map createIndex() {
    }

    protected List createList() {
    }

    @Override  // org.dom4j.tree.DefaultElement
    public Element element(String s) {
        return this.asElement(this.elementIndex().get(s));
    }

    @Override  // org.dom4j.tree.DefaultElement
    public Element element(QName qName0) {
    }

    protected Map elementIndex() {
        if(this.elementIndex == null) {
            this.elementIndex = this.createElementIndex();
            Iterator iterator0 = this.elementIterator();
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                this.addToElementIndex(((Element)object0));
            }
        }
        return this.elementIndex;
    }

    @Override  // org.dom4j.tree.AbstractElement
    public List elements(String s) {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public List elements(QName qName0) {
    }

    protected void removeFromAttributeIndex(Object object0, Attribute attribute0) {
    }

    protected void removeFromAttributeIndex(Attribute attribute0) {
    }

    protected void removeFromElementIndex(Object object0, Element element0) {
    }

    protected void removeFromElementIndex(Element element0) {
        QName qName0 = element0.getQName();
        String s = qName0.getName();
        this.removeFromElementIndex(qName0, element0);
        this.removeFromElementIndex(s, element0);
    }

    @Override  // org.dom4j.tree.DefaultElement
    public boolean removeNode(Node node0) {
        if(super.removeNode(node0)) {
            if(this.elementIndex != null && ((node0 instanceof Element))) {
                this.removeFromElementIndex(((Element)node0));
                return true;
            }
            if(this.attributeIndex != null && ((node0 instanceof Attribute))) {
                this.removeFromAttributeIndex(((Attribute)node0));
            }
            return true;
        }
        return false;
    }
}

