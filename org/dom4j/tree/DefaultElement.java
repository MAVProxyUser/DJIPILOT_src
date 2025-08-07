package org.dom4j.tree;

import java.util.Iterator;
import java.util.List;
import org.dom4j.Attribute;
import org.dom4j.Branch;
import org.dom4j.Document;
import org.dom4j.DocumentFactory;
import org.dom4j.Element;
import org.dom4j.Namespace;
import org.dom4j.Node;
import org.dom4j.ProcessingInstruction;
import org.dom4j.QName;

public class DefaultElement extends AbstractElement {
    private static final transient DocumentFactory DOCUMENT_FACTORY;
    private Object attributes;
    private Object content;
    private Branch parentBranch;
    private QName qname;

    static {
    }

    public DefaultElement(String s) {
    }

    public DefaultElement(String s, Namespace namespace0) {
        this.qname = DefaultElement.DOCUMENT_FACTORY.createQName(s, namespace0);
    }

    public DefaultElement(QName qName0) {
    }

    public DefaultElement(QName qName0, int v) {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public void add(Attribute attribute0) {
    }

    @Override  // org.dom4j.tree.AbstractElement
    protected void addNewNode(Node node0) {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public List additionalNamespaces() {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public List additionalNamespaces(String s) {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public Attribute attribute(int v) {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public Attribute attribute(String s) {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public Attribute attribute(String s, Namespace namespace0) {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public Attribute attribute(QName qName0) {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public int attributeCount() {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public Iterator attributeIterator() {
    }

    @Override  // org.dom4j.tree.AbstractElement
    protected List attributeList() {
    }

    @Override  // org.dom4j.tree.AbstractElement
    protected List attributeList(int v) {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public List attributes() {
        return new ContentListFacade(this, this.attributeList());
    }

    @Override  // org.dom4j.Branch
    public void clearContent() {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public Object clone() {
    }

    @Override  // org.dom4j.tree.AbstractBranch
    protected List contentList() {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public List declaredNamespaces() {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public Element element(String s) {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public Element element(String s, Namespace namespace0) {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public Element element(QName qName0) {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public Document getDocument() {
    }

    @Override  // org.dom4j.tree.AbstractElement
    protected DocumentFactory getDocumentFactory() {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public Namespace getNamespaceForPrefix(String s) {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public Namespace getNamespaceForURI(String s) {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public Element getParent() {
    }

    @Override  // org.dom4j.Element
    public QName getQName() {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public String getStringValue() {
    }

    @Override  // org.dom4j.tree.AbstractBranch, org.dom4j.Element
    public String getText() {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public int indexOf(Node node0) {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public Node node(int v) {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public int nodeCount() {
        Object object0 = this.content;
        if((object0 instanceof List)) {
            return ((List)object0).size();
        }
        return object0 == null ? 0 : 1;
    }

    @Override  // org.dom4j.tree.AbstractElement
    public Iterator nodeIterator() {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public ProcessingInstruction processingInstruction(String s) {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public List processingInstructions() {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public List processingInstructions(String s) {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public boolean remove(Attribute attribute0) {
    }

    @Override  // org.dom4j.tree.AbstractElement
    protected boolean removeNode(Node node0) {
    }

    @Override  // org.dom4j.tree.AbstractElement
    public boolean removeProcessingInstruction(String s) {
        Object object0 = this.content;
        if((object0 instanceof List)) {
            Iterator iterator0 = ((List)object0).iterator();
            while(iterator0.hasNext()) {
                Object object1 = iterator0.next();
                Node node0 = (Node)object1;
                if(!(node0 instanceof ProcessingInstruction) || !s.equals(((ProcessingInstruction)node0).getName())) {
                    continue;
                }
                iterator0.remove();
                return true;
            }
        }
        else if(((object0 instanceof ProcessingInstruction)) && (s.equals(((ProcessingInstruction)object0).getName()))) {
            this.content = null;
            return true;
        }
        return false;
    }

    protected void setAttributeList(List list0) {
    }

    @Override  // org.dom4j.Element
    public void setAttributes(List list0) {
    }

    @Override  // org.dom4j.Branch
    public void setContent(List list0) {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public void setDocument(Document document0) {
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

