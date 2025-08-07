package org.dom4j.swing;

import java.util.Enumeration;
import java.util.List;
import javax.swing.tree.TreeNode;
import org.dom4j.Branch;
import org.dom4j.Node;

public class BranchTreeNode extends LeafTreeNode {
    protected List children;

    public BranchTreeNode() {
    }

    public BranchTreeNode(TreeNode treeNode0, Branch branch0) {
    }

    public BranchTreeNode(Branch branch0) {
    }

    @Override  // org.dom4j.swing.LeafTreeNode
    public Enumeration children() {
        return new Enumeration() {
            private int index;

            @Override
            public boolean hasMoreElements() {
            }

            @Override
            public Object nextElement() {
            }

            public TreeNode nextElement() {
                int v = this.index + 1;
                this.index = v;
                return BranchTreeNode.this.getChildAt(v);
            }
        };
    }

    protected List createChildList() {
    }

    protected TreeNode createChildTreeNode(Node node0) {
    }

    @Override  // org.dom4j.swing.LeafTreeNode
    public boolean getAllowsChildren() {
    }

    @Override  // org.dom4j.swing.LeafTreeNode
    public TreeNode getChildAt(int v) {
        return (TreeNode)this.getChildList().get(v);
    }

    @Override  // org.dom4j.swing.LeafTreeNode
    public int getChildCount() {
    }

    protected List getChildList() {
    }

    @Override  // org.dom4j.swing.LeafTreeNode
    public int getIndex(TreeNode treeNode0) {
    }

    protected Branch getXmlBranch() {
    }

    @Override  // org.dom4j.swing.LeafTreeNode
    public boolean isLeaf() {
    }

    @Override  // org.dom4j.swing.LeafTreeNode
    public String toString() {
        return this.xmlNode.getName();
    }
}

