package org.objectweb.asm.tree;

import java.util.ListIterator;
import org.objectweb.asm.MethodVisitor;

public class InsnList {
    AbstractInsnNode[] cache;
    private AbstractInsnNode first;
    private AbstractInsnNode last;
    private int size;

    public void accept(MethodVisitor methodVisitor0) {
        for(AbstractInsnNode abstractInsnNode0 = this.first; abstractInsnNode0 != null; abstractInsnNode0 = abstractInsnNode0.next) {
            abstractInsnNode0.accept(methodVisitor0);
        }
    }

    public void add(AbstractInsnNode abstractInsnNode0) {
    }

    public void add(InsnList insnList0) {
    }

    public void clear() {
        this.removeAll(false);
    }

    public boolean contains(AbstractInsnNode abstractInsnNode0) {
    }

    public AbstractInsnNode get(int v) {
    }

    public AbstractInsnNode getFirst() {
    }

    public AbstractInsnNode getLast() {
    }

    public int indexOf(AbstractInsnNode abstractInsnNode0) {
    }

    public void insert(AbstractInsnNode abstractInsnNode0) {
    }

    public void insert(AbstractInsnNode abstractInsnNode0, AbstractInsnNode abstractInsnNode1) {
    }

    public void insert(AbstractInsnNode abstractInsnNode0, InsnList insnList0) {
    }

    public void insert(InsnList insnList0) {
    }

    public void insertBefore(AbstractInsnNode abstractInsnNode0, AbstractInsnNode abstractInsnNode1) {
    }

    public void insertBefore(AbstractInsnNode abstractInsnNode0, InsnList insnList0) {
    }

    public ListIterator iterator() {
    }

    public ListIterator iterator(int v) {
    }

    public void remove(AbstractInsnNode abstractInsnNode0) {
        --this.size;
        AbstractInsnNode abstractInsnNode1 = abstractInsnNode0.next;
        AbstractInsnNode abstractInsnNode2 = abstractInsnNode0.prev;
        if(abstractInsnNode1 != null) {
            if(abstractInsnNode2 == null) {
                this.first = abstractInsnNode1;
                abstractInsnNode1.prev = null;
            }
            else {
                abstractInsnNode2.next = abstractInsnNode1;
                abstractInsnNode1.prev = abstractInsnNode2;
            }
        }
        else if(abstractInsnNode2 == null) {
            this.first = null;
            this.last = null;
        }
        else {
            abstractInsnNode2.next = null;
            this.last = abstractInsnNode2;
        }
        this.cache = null;
        abstractInsnNode0.index = -1;
        abstractInsnNode0.prev = null;
        abstractInsnNode0.next = null;
    }

    void removeAll(boolean z) {
    }

    public void resetLabels() {
        for(AbstractInsnNode abstractInsnNode0 = this.first; abstractInsnNode0 != null; abstractInsnNode0 = abstractInsnNode0.next) {
            if((abstractInsnNode0 instanceof LabelNode)) {
                ((LabelNode)abstractInsnNode0).resetLabel();
            }
        }
    }

    public void set(AbstractInsnNode abstractInsnNode0, AbstractInsnNode abstractInsnNode1) {
    }

    public int size() {
    }

    public AbstractInsnNode[] toArray() {
    }
}

