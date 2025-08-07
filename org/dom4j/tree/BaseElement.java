package org.dom4j.tree;

import java.util.List;
import org.dom4j.Branch;
import org.dom4j.Document;
import org.dom4j.Element;
import org.dom4j.Namespace;
import org.dom4j.QName;

public class BaseElement extends AbstractElement {
    protected List attributes;
    protected List content;
    private Branch parentBranch;
    private QName qname;

    public BaseElement(String s) {
    }

    public BaseElement(String s, Namespace namespace0) {
    }

    public BaseElement(QName qName0) {
    }

    @Override  // org.dom4j.tree.AbstractElement
    protected List attributeList() {
    }

    @Override  // org.dom4j.tree.AbstractElement
    protected List attributeList(int v) {
    }

    @Override  // org.dom4j.Branch
    public void clearContent() {
    }

    @Override  // org.dom4j.tree.AbstractBranch
    protected List contentList() {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public Document getDocument() {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public Element getParent() {
    }

    @Override  // org.dom4j.Element
    public QName getQName() {
    }

    protected void setAttributeList(List list0) {
    }

    @Override  // org.dom4j.Element
    public void setAttributes(List list0) {
        this.attributes = list0;
        if((list0 instanceof ContentListFacade)) {
            this.attributes = ((ContentListFacade)list0).getBackingList();
        }
    }

    @Override  // org.dom4j.Branch
    public void setContent(List list0) {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public void setDocument(Document document0) {
        if(((this.parentBranch instanceof Document)) || document0 != null) {
            this.parentBranch = document0;
        }
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public void setParent(Element element0) {
    }

    @Override  // org.dom4j.Element
    public void setQName(QName qName0) {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public boolean supportsParent() {
    }
}

