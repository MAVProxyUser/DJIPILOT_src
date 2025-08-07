package org.dom4j.tree;

import java.io.IOException;
import java.io.Writer;
import org.dom4j.Text;
import org.dom4j.Visitor;

public abstract class AbstractText extends AbstractCharacterData implements Text {
    @Override  // org.dom4j.Node
    public void accept(Visitor visitor0) {
    }

    @Override  // org.dom4j.Node
    public String asXML() {
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public short getNodeType() {
    }

    @Override
    public String toString() {
        return super.toString() + " [Text: \"" + this.getText() + "\"]";
    }

    @Override  // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public void write(Writer writer0) throws IOException {
        writer0.write(this.getText());
    }
}

