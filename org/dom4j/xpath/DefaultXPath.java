package org.dom4j.xpath;

import java.io.Serializable;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import org.dom4j.InvalidXPathException;
import org.dom4j.Node;
import org.dom4j.NodeFilter;
import org.dom4j.XPath;
import org.dom4j.XPathException;
import org.jaxen.FunctionContext;
import org.jaxen.JaxenException;
import org.jaxen.NamespaceContext;
import org.jaxen.VariableContext;
import org.jaxen.dom4j.Dom4jXPath;

public class DefaultXPath implements Serializable, NodeFilter, XPath {
    private NamespaceContext namespaceContext;
    private String text;
    private org.jaxen.XPath xpath;

    public DefaultXPath(String s) throws InvalidXPathException {
        this.text = s;
        this.xpath = DefaultXPath.parse(s);
    }

    @Override  // org.dom4j.XPath
    public boolean booleanValueOf(Object object0) {
    }

    @Override  // org.dom4j.XPath
    public Object evaluate(Object object0) {
    }

    protected Object getCompareValue(Node node0) {
    }

    @Override  // org.dom4j.XPath
    public FunctionContext getFunctionContext() {
    }

    @Override  // org.dom4j.XPath
    public NamespaceContext getNamespaceContext() {
    }

    @Override  // org.dom4j.XPath
    public String getText() {
    }

    @Override  // org.dom4j.XPath
    public VariableContext getVariableContext() {
        return this.xpath.getVariableContext();
    }

    protected void handleJaxenException(JaxenException jaxenException0) throws XPathException {
    }

    @Override  // org.dom4j.NodeFilter, org.dom4j.XPath
    public boolean matches(Node node0) {
        try {
            this.setNSContext(node0);
            List list0 = this.xpath.selectNodes(node0);
            if(list0 != null && list0.size() > 0) {
                Object object0 = list0.get(0);
                return (object0 instanceof Boolean) ? ((Boolean)object0).booleanValue() : list0.contains(node0);
            }
        }
        catch(JaxenException jaxenException0) {
            this.handleJaxenException(jaxenException0);
            return false;
        }
        return false;
    }

    @Override  // org.dom4j.XPath
    public Number numberValueOf(Object object0) {
    }

    protected static org.jaxen.XPath parse(String s) {
        try {
            return new Dom4jXPath(s);
        }
        catch(JaxenException jaxenException0) {
            throw new InvalidXPathException(s, jaxenException0.getMessage());
        }
        catch(RuntimeException unused_ex) {
            throw new InvalidXPathException(s);
        }
    }

    protected void removeDuplicates(List list0, Map map0) {
    }

    @Override  // org.dom4j.XPath
    public List selectNodes(Object object0) {
    }

    @Override  // org.dom4j.XPath
    public List selectNodes(Object object0, XPath xPath0) {
        List list0 = this.selectNodes(object0);
        xPath0.sort(list0);
        return list0;
    }

    @Override  // org.dom4j.XPath
    public List selectNodes(Object object0, XPath xPath0, boolean z) {
        List list0 = this.selectNodes(object0);
        xPath0.sort(list0, z);
        return list0;
    }

    @Override  // org.dom4j.XPath
    public Object selectObject(Object object0) {
    }

    @Override  // org.dom4j.XPath
    public Node selectSingleNode(Object object0) {
    }

    @Override  // org.dom4j.XPath
    public void setFunctionContext(FunctionContext functionContext0) {
    }

    protected void setNSContext(Object object0) {
    }

    @Override  // org.dom4j.XPath
    public void setNamespaceContext(NamespaceContext namespaceContext0) {
    }

    @Override  // org.dom4j.XPath
    public void setNamespaceURIs(Map map0) {
    }

    @Override  // org.dom4j.XPath
    public void setVariableContext(VariableContext variableContext0) {
    }

    @Override  // org.dom4j.XPath
    public void sort(List list0) {
    }

    protected void sort(List list0, Map map0) {

        class org.dom4j.xpath.DefaultXPath.1 implements Comparator {
            final Map val$sortValues;

            org.dom4j.xpath.DefaultXPath.1(DefaultXPath defaultXPath0, Map map0) {
            }

            @Override
            public int compare(Object object0, Object object1) {
            }

            public int compare(Node node0, Node node1) {
            }
        }

    }

    @Override  // org.dom4j.XPath
    public void sort(List list0, boolean z) {
    }

    @Override
    public String toString() {
        return "[XPath: " + this.xpath + "]";
    }

    @Override  // org.dom4j.XPath
    public String valueOf(Object object0) {
    }
}

