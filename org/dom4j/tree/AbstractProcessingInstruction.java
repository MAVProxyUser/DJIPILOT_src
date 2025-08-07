package org.dom4j.tree;

import java.io.IOException;
import java.io.Writer;
import java.util.Map.Entry;
import java.util.Map;
import java.util.StringTokenizer;
import org.dom4j.Element;
import org.dom4j.ProcessingInstruction;
import org.dom4j.Visitor;

public abstract class AbstractProcessingInstruction extends AbstractNode implements ProcessingInstruction {
    @Override  // org.dom4j.Node
    public void accept(Visitor visitor0) {
        visitor0.visit(this);
    }

    @Override  // org.dom4j.Node
    public String asXML() {
    }

    private String getName(StringTokenizer stringTokenizer0) {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public String getName() {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public short getNodeType() {
    }

    @Override  // org.dom4j.Node
    public String getPath(Element element0) {
    }

    @Override  // org.dom4j.Node
    public String getUniquePath(Element element0) {
    }

    private String getValue(StringTokenizer stringTokenizer0) {
    }

    protected Map parseValues(String s) {
    }

    @Override  // org.dom4j.ProcessingInstruction
    public boolean removeValue(String s) {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public void setName(String s) {
    }

    @Override  // org.dom4j.ProcessingInstruction
    public void setValue(String s, String s1) {
    }

    @Override  // org.dom4j.ProcessingInstruction
    public void setValues(Map map0) {
    }

    @Override
    public String toString() {
    }

    protected String toString(Map map0) {
        StringBuilder stringBuilder0 = new StringBuilder();
        for(Object object0: map0.entrySet()) {
            String s = (String)((Map.Entry)object0).getKey();
            String s1 = (String)((Map.Entry)object0).getValue();
            stringBuilder0.append(s);
            stringBuilder0.append("=\"");
            stringBuilder0.append(s1);
            stringBuilder0.append("\" ");
        }
        stringBuilder0.setLength(stringBuilder0.length() - 1);
        return stringBuilder0.toString();
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public void write(Writer writer0) throws IOException {
    }
}

