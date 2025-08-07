package org.dom4j.tree;

import java.util.Iterator;
import java.util.List;
import org.dom4j.Branch;
import org.dom4j.Comment;
import org.dom4j.Element;
import org.dom4j.Node;
import org.dom4j.ProcessingInstruction;
import org.dom4j.QName;

public abstract class AbstractBranch extends AbstractNode implements Branch {
    protected static final int DEFAULT_CONTENT_LIST_SIZE;

    @Override  // org.dom4j.Branch
    public void add(Comment comment0) {
        this.addNode(comment0);
    }

    @Override  // org.dom4j.Branch
    public void add(Element element0) {
    }

    @Override  // org.dom4j.Branch
    public void add(Node node0) {
    }

    @Override  // org.dom4j.Branch
    public void add(ProcessingInstruction processingInstruction0) {
        this.addNode(processingInstruction0);
    }

    @Override  // org.dom4j.Branch
    public Element addElement(String s) {
    }

    @Override  // org.dom4j.Branch
    public Element addElement(String s, String s1) {
    }

    public Element addElement(String s, String s1, String s2) {
    }

    @Override  // org.dom4j.Branch
    public Element addElement(QName qName0) {
    }

    protected abstract void addNode(int arg1, Node arg2);

    protected abstract void addNode(Node arg1);

    @Override  // org.dom4j.Branch
    public void appendContent(Branch branch0) {
    }

    protected abstract void childAdded(Node arg1);

    protected abstract void childRemoved(Node arg1);

    @Override  // org.dom4j.Branch
    public List content() {
    }

    protected abstract List contentList();

    protected void contentRemoved() {
    }

    protected List createContentList() {
    }

    protected List createContentList(int v) {
    }

    protected List createEmptyList() {
    }

    protected BackedList createResultList() {
    }

    protected List createSingleResultList(Node node0) {
    }

    @Override  // org.dom4j.Branch
    public Element elementByID(String s) {
    }

    protected String elementID(Element element0) {
    }

    protected String getContentAsStringValue(Object object0) {
    }

    protected String getContentAsText(Object object0) {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public String getText() {
    }

    public String getTextTrim() {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public boolean hasContent() {
    }

    @Override  // org.dom4j.Branch
    public int indexOf(Node node0) {
    }

    protected void invalidNodeTypeAddException(Node node0) {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public boolean isReadOnly() {
    }

    @Override  // org.dom4j.Branch
    public Node node(int v) {
    }

    @Override  // org.dom4j.Branch
    public int nodeCount() {
    }

    @Override  // org.dom4j.Branch
    public Iterator nodeIterator() {
        return this.contentList().iterator();
    }

    @Override  // org.dom4j.Branch
    public boolean remove(Comment comment0) {
    }

    @Override  // org.dom4j.Branch
    public boolean remove(Element element0) {
        return this.removeNode(element0);
    }

    @Override  // org.dom4j.Branch
    public boolean remove(Node node0) {
    }

    @Override  // org.dom4j.Branch
    public boolean remove(ProcessingInstruction processingInstruction0) {
    }

    protected abstract boolean removeNode(Node arg1);

    @Override  // org.dom4j.Branch
    public void setProcessingInstructions(List list0) {
    }
}

