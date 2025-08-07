package org.parboiled;

import org.parboiled.matchers.Matcher;
import org.parboiled.trees.TreeNode;

public interface Node extends TreeNode {
    int getEndIndex();

    String getLabel();

    Matcher getMatcher();

    int getStartIndex();

    Object getValue();

    boolean hasError();
}

