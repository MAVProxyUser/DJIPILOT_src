package org.dom4j.rule.pattern;

import org.dom4j.Node;
import org.dom4j.NodeFilter;
import org.dom4j.rule.Pattern;

public class DefaultPattern implements Pattern {
    private NodeFilter filter;

    public DefaultPattern(NodeFilter nodeFilter0) {
        this.filter = nodeFilter0;
    }

    @Override  // org.dom4j.rule.Pattern
    public short getMatchType() {
        return 0;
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

