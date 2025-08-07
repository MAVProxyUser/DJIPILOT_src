package org.dom4j.tree;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.dom4j.Node;

public class BackedList extends ArrayList {
    private AbstractBranch branch;
    private List branchContent;

    public BackedList(AbstractBranch abstractBranch0, List list0) {
    }

    public BackedList(AbstractBranch abstractBranch0, List list0, int v) {
    }

    public BackedList(AbstractBranch abstractBranch0, List list0, List list1) {
        super(list1);
        this.branch = abstractBranch0;
        this.branchContent = list0;
    }

    @Override
    public void add(int v, Object object0) {
    }

    public void add(int v, Node node0) {
    }

    @Override
    public boolean add(Object object0) {
    }

    public boolean add(Node node0) {
        this.branch.addNode(node0);
        return super.add(node0);
    }

    @Override
    public boolean addAll(int v, Collection collection0) {
    }

    @Override
    public boolean addAll(Collection collection0) {
    }

    public void addLocal(Node node0) {
    }

    @Override
    public void clear() {
    }

    @Override
    public Object remove(int v) {
    }

    public Node remove(int v) {
    }

    @Override
    public boolean remove(Object object0) {
    }

    @Override
    public Object set(int v, Object object0) {
    }

    public Node set(int v, Node node0) {
    }
}

