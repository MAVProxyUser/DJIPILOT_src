package org.dom4j.rule;

import org.dom4j.Node;
import org.dom4j.NodeFilter;

public interface Pattern extends NodeFilter {
    public static final short ANY_NODE;
    public static final double DEFAULT_PRIORITY;
    public static final short NONE;
    public static final short NUMBER_OF_TYPES;

    short getMatchType();

    String getMatchesNodeName();

    double getPriority();

    Pattern[] getUnionPatterns();

    @Override  // org.dom4j.NodeFilter
    boolean matches(Node arg1);
}

