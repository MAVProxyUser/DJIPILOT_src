package org.dom4j.swing;

import java.util.Enumeration;
import javax.swing.tree.TreeNode;
import org.dom4j.Node;

public class LeafTreeNode implements TreeNode {
    protected static final Enumeration EMPTY_ENUMERATION;
    private TreeNode parent;
    protected Node xmlNode;

    static {
    }

    public LeafTreeNode() {
    }

    public LeafTreeNode(TreeNode treeNode0, Node node0) {
    }

    public LeafTreeNode(Node node0) {
    }

    public Enumeration children() {
    }

    public boolean getAllowsChildren() {
    }

    public TreeNode getChildAt(int v) {
    }

    public int getChildCount() {
        return 0;
    }

    public int getIndex(TreeNode treeNode0) {
    }

    public TreeNode getParent() {
    }

    public Node getXmlNode() {
    }

    public boolean isLeaf() {
    }

    public void setParent(LeafTreeNode leafTreeNode0) {
    }

    @Override
    public String toString() {
    }

    class org.dom4j.swing.LeafTreeNode.1 implements Enumeration {
        @Override
        public boolean hasMoreElements() {
        }

        @Override
        public Object nextElement() {
        }
    }

}

