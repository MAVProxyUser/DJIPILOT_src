package org.parboiled.trees;

import java.util.List;

public class ImmutableTreeNode extends ImmutableGraphNode implements TreeNode {
    private TreeNode parent;

    public ImmutableTreeNode() {
    }

    public ImmutableTreeNode(List list0) {
        super(list0);
        this.acquireChildren();
    }

    protected void acquireChildren() {
    }

    @Override  // org.parboiled.trees.TreeNode
    public TreeNode getParent() {
        return this.parent;
    }
}

