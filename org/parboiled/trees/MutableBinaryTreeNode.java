package org.parboiled.trees;

public interface MutableBinaryTreeNode extends BinaryTreeNode, MutableTreeNode {
    void setLeft(MutableBinaryTreeNode arg1);

    void setRight(MutableBinaryTreeNode arg1);
}

