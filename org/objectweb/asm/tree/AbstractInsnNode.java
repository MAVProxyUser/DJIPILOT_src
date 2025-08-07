package org.objectweb.asm.tree;

import java.util.List;
import java.util.Map;
import org.objectweb.asm.MethodVisitor;

public abstract class AbstractInsnNode {
    public static final int FIELD_INSN;
    public static final int FRAME;
    public static final int IINC_INSN;
    public static final int INSN;
    public static final int INT_INSN;
    public static final int INVOKE_DYNAMIC_INSN;
    public static final int JUMP_INSN;
    public static final int LABEL;
    public static final int LDC_INSN;
    public static final int LINE;
    public static final int LOOKUPSWITCH_INSN;
    public static final int METHOD_INSN;
    public static final int MULTIANEWARRAY_INSN;
    public static final int TABLESWITCH_INSN;
    public static final int TYPE_INSN;
    public static final int VAR_INSN;
    int index;
    public List invisibleTypeAnnotations;
    AbstractInsnNode next;
    protected int opcode;
    AbstractInsnNode prev;
    public List visibleTypeAnnotations;

    protected AbstractInsnNode(int v) {
    }

    public abstract void accept(MethodVisitor arg1);

    protected final void acceptAnnotations(MethodVisitor methodVisitor0) {
    }

    static LabelNode clone(LabelNode labelNode0, Map map0) {
    }

    static LabelNode[] clone(List list0, Map map0) {
        LabelNode[] arr_labelNode = new LabelNode[list0.size()];
        for(int v = 0; v < arr_labelNode.length; ++v) {
            arr_labelNode[v] = (LabelNode)map0.get(list0.get(v));
        }
        return arr_labelNode;
    }

    public abstract AbstractInsnNode clone(Map arg1);

    protected final AbstractInsnNode cloneAnnotations(AbstractInsnNode abstractInsnNode0) {
    }

    public AbstractInsnNode getNext() {
        return this.next;
    }

    public int getOpcode() {
    }

    public AbstractInsnNode getPrevious() {
    }

    public abstract int getType();
}

