package org.dom4j.rule.pattern;

import org.dom4j.Node;
import org.dom4j.rule.Pattern;

public class NodeTypePattern implements Pattern {
    public static final NodeTypePattern ANY_ATTRIBUTE;
    public static final NodeTypePattern ANY_COMMENT;
    public static final NodeTypePattern ANY_DOCUMENT;
    public static final NodeTypePattern ANY_ELEMENT;
    public static final NodeTypePattern ANY_PROCESSING_INSTRUCTION;
    public static final NodeTypePattern ANY_TEXT;
    private short nodeType;

    static {
    }

    public NodeTypePattern(short v) {
    }

    @Override  // org.dom4j.rule.Pattern
    public short getMatchType() {
    }

    @Override  // org.dom4j.rule.Pattern
    public String getMatchesNodeName() {
    }

    @Override  // org.dom4j.rule.Pattern
    public double getPriority() {
    }

    @Override  // org.dom4j.rule.Pattern
    public Pattern[] getUnionPatterns() {
    }

    @Override  // org.dom4j.rule.Pattern
    public boolean matches(Node node0) {
    }
}

