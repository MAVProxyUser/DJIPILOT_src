package org.dom4j.tree;

import java.io.IOException;
import java.io.Writer;
import org.dom4j.DocumentType;
import org.dom4j.Element;
import org.dom4j.Visitor;

public abstract class AbstractDocumentType extends AbstractNode implements DocumentType {
    @Override  // org.dom4j.Node
    public void accept(Visitor visitor0) {
    }

    @Override  // org.dom4j.Node
    public String asXML() {
        int v;
        StringBuilder stringBuilder0 = new StringBuilder("<!DOCTYPE ");
        stringBuilder0.append(this.getElementName());
        String s = this.getPublicID();
        if(s != null && s.length() > 0) {
            stringBuilder0.append(" PUBLIC \"");
            stringBuilder0.append(s);
            stringBuilder0.append("\"");
            v = 1;
        }
        else {
            v = 0;
        }
        String s1 = this.getSystemID();
        if(s1 != null && s1.length() > 0) {
            if(v == 0) {
                stringBuilder0.append(" SYSTEM");
            }
            stringBuilder0.append(" \"");
            stringBuilder0.append(s1);
            stringBuilder0.append("\"");
        }
        stringBuilder0.append(">");
        return stringBuilder0.toString();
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

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public String getText() {
    }

    @Override  // org.dom4j.Node
    public String getUniquePath(Element element0) {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public void setName(String s) {
        this.setElementName(s);
    }

    @Override
    public String toString() {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public void write(Writer writer0) throws IOException {
    }
}

