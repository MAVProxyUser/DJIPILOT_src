package org.parboiled.trees;

import org.parboiled.common.Preconditions;

public final class TreeUtils {
    public static void addChild(MutableTreeNode mutableTreeNode0, MutableTreeNode mutableTreeNode1) {
        Preconditions.checkArgNotNull(mutableTreeNode0, "parent");
        mutableTreeNode0.addChild(mutableTreeNode0.getChildren().size(), mutableTreeNode1);
    }

    public static TreeNode getRoot(TreeNode treeNode0) {
        if(treeNode0 == null) {
            return null;
        }
        return treeNode0.getParent() == null ? treeNode0 : TreeUtils.getRoot(treeNode0.getParent());
    }

    public static void removeChild(MutableTreeNode mutableTreeNode0, MutableTreeNode mutableTreeNode1) {
        Preconditions.checkArgNotNull(mutableTreeNode0, "parent");
        int v = mutableTreeNode0.getChildren().indexOf(mutableTreeNode1);
        Preconditions.checkElementIndex(v, mutableTreeNode0.getChildren().size());
        mutableTreeNode0.removeChild(v);
    }

    public static MutableBinaryTreeNode toLeftAssociativity(MutableBinaryTreeNode mutableBinaryTreeNode0) {
        Preconditions.checkArgNotNull(mutableBinaryTreeNode0, "node");
        MutableBinaryTreeNode mutableBinaryTreeNode1 = (MutableBinaryTreeNode)mutableBinaryTreeNode0.right();
        if(mutableBinaryTreeNode1 == null) {
            return mutableBinaryTreeNode0;
        }
        mutableBinaryTreeNode0.setRight(((MutableBinaryTreeNode)mutableBinaryTreeNode1.left()));
        mutableBinaryTreeNode1.setLeft(mutableBinaryTreeNode0);
        return mutableBinaryTreeNode1;
    }
}

