package org.dom4j.tree;

import java.util.Map;
import org.dom4j.Element;
import org.dom4j.Node;

public class FlyweightProcessingInstruction extends AbstractProcessingInstruction {
    protected String target;
    protected String text;
    protected Map values;

    public FlyweightProcessingInstruction() {
    }

    public FlyweightProcessingInstruction(String s, String s1) {
    }

    public FlyweightProcessingInstruction(String s, Map map0) {
    }

    @Override  // org.dom4j.tree.AbstractNode
    protected Node createXPathResult(Element element0) {
    }

    @Override  // org.dom4j.ProcessingInstruction
    public String getTarget() {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.ProcessingInstruction
    public String getText() {
    }

    @Override  // org.dom4j.ProcessingInstruction
    public String getValue(String s) {
        String s1 = (String)this.values.get(s);
        return s1 == null ? "" : s1;
    }

    @Override  // org.dom4j.ProcessingInstruction
    public Map getValues() {
    }

    @Override  // org.dom4j.ProcessingInstruction
    public void setTarget(String s) {
    }
}

