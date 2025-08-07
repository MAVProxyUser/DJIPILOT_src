package org.parboiled.trees;

import java.util.List;

public class MutableTreeNodeImpl implements MutableTreeNode {
    private final List children;
    private final List childrenView;
    private MutableTreeNode parent;

    @Override  // org.parboiled.trees.MutableTreeNode
    public void addChild(int v, MutableTreeNode mutableTreeNode0) {
    }

    @Override  // org.parboiled.trees.GraphNode
    public List getChildren() {
    }

    public MutableTreeNode getParent() {
    }

    @Override  // org.parboiled.trees.TreeNode
    public TreeNode getParent() {
    }

    @Override  // org.parboiled.trees.MutableTreeNode
    public MutableTreeNode removeChild(int v) {
    }

    @Override  // org.parboiled.trees.MutableTreeNode
    public void setChild(int v, MutableTreeNode mutableTreeNode0) {
    }

    private static void setParent(MutableTreeNode mutableTreeNode0, MutableTreeNodeImpl mutableTreeNodeImpl0) {
    }
}

