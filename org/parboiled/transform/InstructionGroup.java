package org.parboiled.transform;

import java.util.List;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.InsnList;

class InstructionGroup {
    private final List fields;
    private byte[] groupClassCode;
    private Type groupClassType;
    private final InsnList instructions;
    private String name;
    private final List nodes;
    private final InstructionGraphNode root;

    public InstructionGroup(InstructionGraphNode instructionGraphNode0) {
    }

    public List getFields() {
    }

    public byte[] getGroupClassCode() {
    }

    public Type getGroupClassType() {
        return this.groupClassType;
    }

    public InsnList getInstructions() {
    }

    public String getName() {
    }

    public List getNodes() {
    }

    public InstructionGraphNode getRoot() {
        return this.root;
    }

    public void setGroupClassCode(byte[] arr_b) {
    }

    public void setGroupClassType(Type type0) {
    }

    public void setName(String s) {
    }

    @Override
    public String toString() {
    }
}

