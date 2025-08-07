package org.dom4j.tree;

import java.util.Map;
import org.dom4j.Element;

public class DefaultProcessingInstruction extends FlyweightProcessingInstruction {
    private Element parent;

    public DefaultProcessingInstruction(String s, String s1) {
    }

    public DefaultProcessingInstruction(String s, Map map0) {
        super(s, map0);
    }

    public DefaultProcessingInstruction(Element element0, String s, String s1) {
        super(s, s1);
        this.parent = element0;
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public Element getParent() {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public boolean isReadOnly() {
        return false;
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public void setParent(Element element0) {
    }

    @Override  // org.dom4j.tree.FlyweightProcessingInstruction
    public void setTarget(String s) {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public void setText(String s) {
        this.text = s;
        this.values = this.parseValues(s);
    }

    @Override  // org.dom4j.tree.AbstractProcessingInstruction
    public void setValue(String s, String s1) {
        this.values.put(s, s1);
    }

    @Override  // org.dom4j.tree.AbstractProcessingInstruction
    public void setValues(Map map0) {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public boolean supportsParent() {
    }
}

