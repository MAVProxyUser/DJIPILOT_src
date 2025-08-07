package org.parboiled.matchers;

import org.parboiled.MatcherContext;
import org.parboiled.Rule;
import org.parboiled.matchervisitors.MatcherVisitor;
import org.parboiled.trees.GraphNode;

public interface Matcher extends Rule, GraphNode {
    Object accept(MatcherVisitor arg1);

    boolean areMismatchesMemoed();

    boolean areSubnodesSuppressed();

    String getLabel();

    MatcherContext getSubContext(MatcherContext arg1);

    Object getTag();

    boolean hasCustomLabel();

    boolean isNodeSkipped();

    boolean isNodeSuppressed();

    boolean match(MatcherContext arg1);

    void setTag(Object arg1);
}

