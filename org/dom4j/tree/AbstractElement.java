package org.dom4j.tree;

import java.io.IOException;
import java.io.Writer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.dom4j.Attribute;
import org.dom4j.CDATA;
import org.dom4j.Comment;
import org.dom4j.DocumentFactory;
import org.dom4j.Element;
import org.dom4j.Entity;
import org.dom4j.IllegalAddException;
import org.dom4j.Namespace;
import org.dom4j.Node;
import org.dom4j.ProcessingInstruction;
import org.dom4j.QName;
import org.dom4j.Text;
import org.dom4j.Visitor;
import org.xml.sax.Attributes;

public abstract class AbstractElement extends AbstractBranch implements Element {
    private static final DocumentFactory DOCUMENT_FACTORY;
    protected static final boolean USE_STRINGVALUE_SEPARATOR;
    protected static final boolean VERBOSE_TOSTRING;

    static {
    }

    @Override  // org.dom4j.Node
    public void accept(Visitor visitor0) {
    }

    @Override  // org.dom4j.Element
    public void add(Attribute attribute0) {
    }

    @Override  // org.dom4j.Element
    public void add(CDATA cDATA0) {
    }

    @Override  // org.dom4j.tree.AbstractBranch, org.dom4j.Branch
    public void add(Comment comment0) {
        this.addNode(comment0);
    }

    @Override  // org.dom4j.tree.AbstractBranch, org.dom4j.Branch
    public void add(Element element0) {
    }

    @Override  // org.dom4j.Element
    public void add(Entity entity0) {
    }

    @Override  // org.dom4j.Element
    public void add(Namespace namespace0) {
        this.addNode(namespace0);
    }

    @Override  // org.dom4j.tree.AbstractBranch, org.dom4j.Branch
    public void add(Node node0) {
        switch(node0.getNodeType()) {
            case 1: {
                this.add(((Element)node0));
                return;
            }
            case 2: {
                this.add(((Attribute)node0));
                return;
            }
            case 3: {
                this.add(((Text)node0));
                return;
            }
            case 4: {
                this.add(((CDATA)node0));
                return;
            }
            case 5: {
                this.add(((Entity)node0));
                return;
            }
            case 7: {
                this.add(((ProcessingInstruction)node0));
                return;
            }
            case 8: {
                this.add(((Comment)node0));
                return;
            }
            case 13: {
                this.add(((Namespace)node0));
                return;
            }
            default: {
                this.invalidNodeTypeAddException(node0);
                return;
            }
        }
    }

    @Override  // org.dom4j.tree.AbstractBranch, org.dom4j.Branch
    public void add(ProcessingInstruction processingInstruction0) {
    }

    @Override  // org.dom4j.Element
    public void add(Text text0) {
    }

    @Override  // org.dom4j.Element
    public Element addAttribute(String s, String s1) {
    }

    @Override  // org.dom4j.Element
    public Element addAttribute(QName qName0, String s) {
    }

    @Override  // org.dom4j.Element
    public Element addCDATA(String s) {
    }

    @Override  // org.dom4j.Element
    public Element addComment(String s) {
    }

    @Override  // org.dom4j.tree.AbstractBranch, org.dom4j.Branch
    public Element addElement(String s) {
    }

    @Override  // org.dom4j.Element
    public Element addEntity(String s, String s1) {
    }

    @Override  // org.dom4j.Element
    public Element addNamespace(String s, String s1) {
    }

    protected void addNewNode(int v, Node node0) {
    }

    protected void addNewNode(Node node0) {
    }

    @Override  // org.dom4j.tree.AbstractBranch
    protected void addNode(int v, Node node0) {
        if(node0.getParent() == null) {
            this.addNewNode(v, node0);
            return;
        }
        throw new IllegalAddException(this, node0, "The Node already has an existing parent of \"" + node0.getParent().getQualifiedName() + "\"");
    }

    @Override  // org.dom4j.tree.AbstractBranch
    protected void addNode(Node node0) {
    }

    @Override  // org.dom4j.Element
    public Element addProcessingInstruction(String s, String s1) {
    }

    @Override  // org.dom4j.Element
    public Element addProcessingInstruction(String s, Map map0) {
        this.addNewNode(this.getDocumentFactory().createProcessingInstruction(s, map0));
        return this;
    }

    @Override  // org.dom4j.Element
    public Element addText(String s) {
    }

    @Override  // org.dom4j.Element
    public List additionalNamespaces() {
    }

    public List additionalNamespaces(String s) {
    }

    @Override  // org.dom4j.Element
    public void appendAttributes(Element element0) {
        int v = element0.attributeCount();
        for(int v1 = 0; v1 < v; ++v1) {
            Attribute attribute0 = element0.attribute(v1);
            if(attribute0.supportsParent()) {
                this.addAttribute(attribute0.getQName(), attribute0.getValue());
            }
            else {
                this.add(attribute0);
            }
        }
    }

    @Override  // org.dom4j.Node
    public String asXML() {
    }

    @Override  // org.dom4j.Element
    public Attribute attribute(int v) {
        return (Attribute)this.attributeList().get(v);
    }

    @Override  // org.dom4j.Element
    public Attribute attribute(String s) {
    }

    public Attribute attribute(String s, Namespace namespace0) {
        return this.attribute(this.getDocumentFactory().createQName(s, namespace0));
    }

    @Override  // org.dom4j.Element
    public Attribute attribute(QName qName0) {
    }

    @Override  // org.dom4j.Element
    public int attributeCount() {
    }

    @Override  // org.dom4j.Element
    public Iterator attributeIterator() {
    }

    protected abstract List attributeList();

    protected abstract List attributeList(int arg1);

    @Override  // org.dom4j.Element
    public String attributeValue(String s) {
    }

    @Override  // org.dom4j.Element
    public String attributeValue(String s, String s1) {
        String s2 = this.attributeValue(s);
        return s2 == null ? s1 : s2;
    }

    @Override  // org.dom4j.Element
    public String attributeValue(QName qName0) {
    }

    @Override  // org.dom4j.Element
    public String attributeValue(QName qName0, String s) {
        String s1 = this.attributeValue(qName0);
        return s1 == null ? s : s1;
    }

    @Override  // org.dom4j.Element
    public List attributes() {
    }

    @Override  // org.dom4j.tree.AbstractBranch
    protected void childAdded(Node node0) {
    }

    @Override  // org.dom4j.tree.AbstractBranch
    protected void childRemoved(Node node0) {
    }

    protected List createAttributeList() {
        return this.createAttributeList(5);
    }

    protected List createAttributeList(int v) {
    }

    @Override  // org.dom4j.Element
    public Element createCopy() {
        Element element0 = this.createElement(this.getQName());
        element0.appendAttributes(this);
        element0.appendContent(this);
        return element0;
    }

    @Override  // org.dom4j.Element
    public Element createCopy(String s) {
    }

    @Override  // org.dom4j.Element
    public Element createCopy(QName qName0) {
    }

    protected Element createElement(String s) {
    }

    protected Element createElement(QName qName0) {
        return this.getDocumentFactory().createElement(qName0);
    }

    protected Iterator createSingleIterator(Object object0) {
    }

    @Override  // org.dom4j.Element
    public List declaredNamespaces() {
    }

    @Override  // org.dom4j.Element
    public Element element(String s) {
    }

    public Element element(String s, Namespace namespace0) {
        return this.element(this.getDocumentFactory().createQName(s, namespace0));
    }

    @Override  // org.dom4j.Element
    public Element element(QName qName0) {
    }

    @Override  // org.dom4j.Element
    public Iterator elementIterator() {
    }

    @Override  // org.dom4j.Element
    public Iterator elementIterator(String s) {
    }

    public Iterator elementIterator(String s, Namespace namespace0) {
    }

    @Override  // org.dom4j.Element
    public Iterator elementIterator(QName qName0) {
    }

    @Override  // org.dom4j.Element
    public String elementText(String s) {
    }

    @Override  // org.dom4j.Element
    public String elementText(QName qName0) {
    }

    @Override  // org.dom4j.Element
    public String elementTextTrim(String s) {
    }

    @Override  // org.dom4j.Element
    public String elementTextTrim(QName qName0) {
        Element element0 = this.element(qName0);
        return element0 == null ? null : element0.getTextTrim();
    }

    @Override  // org.dom4j.Element
    public List elements() {
    }

    @Override  // org.dom4j.Element
    public List elements(String s) {
        List list0 = this.createResultList();
        for(Object object0: this.contentList()) {
            Node node0 = (Node)object0;
            if(!(node0 instanceof Element) || !s.equals(((Element)node0).getName())) {
                continue;
            }
            ((BackedList)list0).addLocal(((Element)node0));
        }
        return list0;
    }

    public List elements(String s, Namespace namespace0) {
    }

    @Override  // org.dom4j.Element
    public List elements(QName qName0) {
        List list0 = this.createResultList();
        for(Object object0: this.contentList()) {
            Node node0 = (Node)object0;
            if(!(node0 instanceof Element) || !qName0.equals(((Element)node0).getQName())) {
                continue;
            }
            ((BackedList)list0).addLocal(((Element)node0));
        }
        return list0;
    }

    public void ensureAttributesCapacity(int v) {
    }

    @Override  // org.dom4j.Element
    public Object getData() {
        return this.getText();
    }

    @Override  // org.dom4j.tree.AbstractNode
    protected DocumentFactory getDocumentFactory() {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public String getName() {
    }

    @Override  // org.dom4j.Element
    public Namespace getNamespace() {
    }

    @Override  // org.dom4j.Element
    public Namespace getNamespaceForPrefix(String s) {
    }

    @Override  // org.dom4j.Element
    public Namespace getNamespaceForURI(String s) {
    }

    @Override  // org.dom4j.Element
    public String getNamespacePrefix() {
    }

    @Override  // org.dom4j.Element
    public String getNamespaceURI() {
        return this.getQName().getNamespaceURI();
    }

    @Override  // org.dom4j.Element
    public List getNamespacesForURI(String s) {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public short getNodeType() {
    }

    @Override  // org.dom4j.Node
    public String getPath(Element element0) {
    }

    @Override  // org.dom4j.Element
    public QName getQName(String s) {
    }

    @Override  // org.dom4j.Element
    public String getQualifiedName() {
    }

    @Override  // org.dom4j.Element, org.dom4j.tree.AbstractNode, org.dom4j.Node
    public String getStringValue() {
    }

    @Override  // org.dom4j.Node
    public String getUniquePath(Element element0) {
    }

    public String getXPathNameStep() {
    }

    @Override  // org.dom4j.Element
    public Node getXPathResult(int v) {
    }

    @Override  // org.dom4j.Element
    public boolean hasMixedContent() {
    }

    @Override  // org.dom4j.tree.AbstractBranch, org.dom4j.Branch
    public int indexOf(Node node0) {
    }

    @Override  // org.dom4j.Element
    public boolean isRootElement() {
    }

    @Override  // org.dom4j.Element
    public boolean isTextOnly() {
    }

    @Override  // org.dom4j.tree.AbstractBranch, org.dom4j.Branch
    public Node node(int v) {
    }

    @Override  // org.dom4j.tree.AbstractBranch, org.dom4j.Branch
    public int nodeCount() {
    }

    @Override  // org.dom4j.tree.AbstractBranch, org.dom4j.Branch
    public Iterator nodeIterator() {
    }

    @Override  // org.dom4j.Branch
    public void normalize() {
        List list0 = this.contentList();
        int v = 0;
        while(true) {
            Text text0 = null;
            while(true) {
            label_3:
                if(v >= list0.size()) {
                    return;
                }
                Node node0 = (Node)list0.get(v);
                if((node0 instanceof Text)) {
                    if(text0 != null) {
                        text0.appendText(((Text)node0).getText());
                        this.remove(((Text)node0));
                        goto label_3;
                    }
                    String s = ((Text)node0).getText();
                    if(s != null && s.length() > 0) {
                        ++v;
                        text0 = (Text)node0;
                        goto label_3;
                    }
                    this.remove(((Text)node0));
                    goto label_3;
                }
                if((node0 instanceof Element)) {
                    ((Element)node0).normalize();
                }
                ++v;
                break;
            }
        }
    }

    @Override  // org.dom4j.Branch
    public ProcessingInstruction processingInstruction(String s) {
    }

    @Override  // org.dom4j.Branch
    public List processingInstructions() {
        List list0 = this.createResultList();
        for(Object object0: this.contentList()) {
            Node node0 = (Node)object0;
            if(!(node0 instanceof ProcessingInstruction)) {
                continue;
            }
            ((BackedList)list0).addLocal(((ProcessingInstruction)node0));
        }
        return list0;
    }

    @Override  // org.dom4j.Branch
    public List processingInstructions(String s) {
    }

    @Override  // org.dom4j.Element
    public boolean remove(Attribute attribute0) {
        List list0 = this.attributeList();
        boolean z = list0.remove(attribute0);
        if(z) {
            this.childRemoved(attribute0);
            return z;
        }
        Attribute attribute1 = this.attribute(attribute0.getQName());
        if(attribute1 != null) {
            list0.remove(attribute1);
            return true;
        }
        return z;
    }

    @Override  // org.dom4j.Element
    public boolean remove(CDATA cDATA0) {
    }

    @Override  // org.dom4j.tree.AbstractBranch, org.dom4j.Branch
    public boolean remove(Comment comment0) {
        return this.removeNode(comment0);
    }

    @Override  // org.dom4j.tree.AbstractBranch, org.dom4j.Branch
    public boolean remove(Element element0) {
    }

    @Override  // org.dom4j.Element
    public boolean remove(Entity entity0) {
    }

    @Override  // org.dom4j.Element
    public boolean remove(Namespace namespace0) {
    }

    @Override  // org.dom4j.tree.AbstractBranch, org.dom4j.Branch
    public boolean remove(Node node0) {
    }

    @Override  // org.dom4j.tree.AbstractBranch, org.dom4j.Branch
    public boolean remove(ProcessingInstruction processingInstruction0) {
    }

    @Override  // org.dom4j.Element
    public boolean remove(Text text0) {
    }

    @Override  // org.dom4j.tree.AbstractBranch
    protected boolean removeNode(Node node0) {
        boolean z = this.contentList().remove(node0);
        if(z) {
            this.childRemoved(node0);
        }
        return z;
    }

    @Override  // org.dom4j.Branch
    public boolean removeProcessingInstruction(String s) {
        Iterator iterator0 = this.contentList().iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            Node node0 = (Node)object0;
            if(!(node0 instanceof ProcessingInstruction) || !s.equals(((ProcessingInstruction)node0).getName())) {
                continue;
            }
            iterator0.remove();
            return true;
        }
        return false;
    }

    @Override  // org.dom4j.Element
    public void setAttributeValue(String s, String s1) {
    }

    @Override  // org.dom4j.Element
    public void setAttributeValue(QName qName0, String s) {
    }

    public void setAttributes(Attributes attributes0, NamespaceStack namespaceStack0, boolean z) {
    }

    @Override  // org.dom4j.Element
    public void setData(Object object0) {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public void setName(String s) {
    }

    public void setNamespace(Namespace namespace0) {
        this.setQName(this.getDocumentFactory().createQName(this.getName(), namespace0));
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public void setText(String s) {
    }

    @Override
    public String toString() {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public void write(Writer writer0) throws IOException {
    }
}

