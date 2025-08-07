package org.dom4j.tree;

import org.dom4j.CharacterData;
import org.dom4j.Element;

public abstract class AbstractCharacterData extends AbstractNode implements CharacterData {
    @Override  // org.dom4j.CharacterData
    public void appendText(String s) {
    }

    @Override  // org.dom4j.Node
    public String getPath(Element element0) {
    }

    @Override  // org.dom4j.Node
    public String getUniquePath(Element element0) {
    }
}

