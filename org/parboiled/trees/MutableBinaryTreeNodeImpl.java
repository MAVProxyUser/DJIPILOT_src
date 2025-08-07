package org.parboiled.trees;

public class MutableBinaryTreeNodeImpl extends MutableTreeNodeImpl implements BinaryTreeNode {
    public void addChild(int v, MutableBinaryTreeNode mutableBinaryTreeNode0) {
    }

    @Override  // org.parboiled.trees.MutableTreeNodeImpl
    public void addChild(int v, MutableTreeNode mutableTreeNode0) {
    }

    @Override  // org.parboiled.trees.BinaryTreeNode
    public BinaryTreeNode left() {
    }

    public MutableBinaryTreeNode left() {
    }

    public MutableBinaryTreeNode removeChild(int v) {
    }

    @Override  // org.parboiled.trees.MutableTreeNodeImpl
    public MutableTreeNode removeChild(int v) {
        return this.removeChild(v);
    }

    @Override  // org.parboiled.trees.BinaryTreeNode
    public BinaryTreeNode right() {
    }

    public MutableBinaryTreeNode right() {
    }

    public void setLeft(MutableBinaryTreeNode mutableBinaryTreeNode0) {
    }

    public void setRight(MutableBinaryTreeNode mutableBinaryTreeNode0) {
    }
}

