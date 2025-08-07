package org.parboiled.trees;

public interface MutableTreeNode extends TreeNode {
    void addChild(int arg1, MutableTreeNode arg2);

    MutableTreeNode removeChild(int arg1);

    void setChild(int arg1, MutableTreeNode arg2);
}

