package org.dom4j.tree;

import java.util.AbstractList;
import java.util.Collection;
import java.util.List;
import org.dom4j.Node;

public class ContentListFacade extends AbstractList {
    private AbstractBranch branch;
    private List branchContent;

    public ContentListFacade(AbstractBranch abstractBranch0, List list0) {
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
    }

    @Override
    public boolean addAll(int v, Collection collection0) {
    }

    @Override
    public boolean addAll(Collection collection0) {
        int v = this.branchContent.size();
        for(Object object0: collection0) {
            this.add(((Node)object0));
            ++v;
        }
        return v == this.branchContent.size();
    }

    protected Node asNode(Object object0) {
    }

    @Override
    public void clear() {
    }

    @Override
    public boolean contains(Object object0) {
    }

    @Override
    public boolean containsAll(Collection collection0) {
    }

    @Override
    public Object get(int v) {
    }

    public Node get(int v) {
    }

    protected List getBackingList() {
    }

    @Override
    public int indexOf(Object object0) {
    }

    @Override
    public boolean isEmpty() {
        return this.branchContent.isEmpty();
    }

    @Override
    public int lastIndexOf(Object object0) {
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
    public boolean removeAll(Collection collection0) {
    }

    @Override
    public Object set(int v, Object object0) {
    }

    public Node set(int v, Node node0) {
    }

    @Override
    public int size() {
    }

    @Override
    public Object[] toArray() {
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
    }
}

