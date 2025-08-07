package org.parboiled.transform;

import java.util.Collection;
import java.util.List;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.analysis.BasicValue;
import org.parboiled.common.Preconditions;

class InstructionGraphNode extends BasicValue {
    private InstructionGroup group;
    private AbstractInsnNode instruction;
    private boolean isActionRoot;
    private final boolean isCallOnContextAware;
    private final boolean isVarInitRoot;
    private final boolean isXLoad;
    private final boolean isXStore;
    private final List predecessors;
    private final BasicValue resultValue;

    public InstructionGraphNode(AbstractInsnNode abstractInsnNode0, BasicValue basicValue0) {
    }

    public void addPredecessor(InstructionGraphNode instructionGraphNode0) {
    }

    public void addPredecessors(Collection collection0) {
        Preconditions.checkArgNotNull(collection0, "preds");
        for(Object object0: collection0) {
            BasicValue basicValue0 = (BasicValue)object0;
            if(!(basicValue0 instanceof InstructionGraphNode)) {
                continue;
            }
            this.addPredecessor(((InstructionGraphNode)basicValue0));
        }
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicValue
    public boolean equals(Object object0) {
        return object0 == this;
    }

    public InstructionGroup getGroup() {
    }

    public AbstractInsnNode getInstruction() {
    }

    public List getPredecessors() {
    }

    public BasicValue getResultValue() {
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicValue
    public int getSize() {
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicValue
    public int hashCode() {
    }

    public boolean isActionRoot() {
    }

    public boolean isCallOnContextAware() {
    }

    public boolean isVarInitRoot() {
    }

    public boolean isXLoad() {
    }

    public boolean isXStore() {
        return this.isXStore;
    }

    public void setGroup(InstructionGroup instructionGroup0) {
    }

    public void setInstruction(AbstractInsnNode abstractInsnNode0) {
        this.instruction = abstractInsnNode0;
    }

    public void setIsActionRoot() {
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicValue
    public String toString() {
    }
}

