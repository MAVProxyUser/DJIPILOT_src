package org.objectweb.asm.tree;

import java.util.List;
import java.util.Map;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;

public class TableSwitchInsnNode extends AbstractInsnNode {
    public LabelNode dflt;
    public List labels;
    public int max;
    public int min;

    public TableSwitchInsnNode(int v, int v1, LabelNode labelNode0, LabelNode[] arr_labelNode) {
    }

    @Override  // org.objectweb.asm.tree.AbstractInsnNode
    public void accept(MethodVisitor methodVisitor0) {
        Label[] arr_label = new Label[this.labels.size()];
        for(int v = 0; v < arr_label.length; ++v) {
            arr_label[v] = ((LabelNode)this.labels.get(v)).getLabel();
        }
        methodVisitor0.visitTableSwitchInsn(this.min, this.max, this.dflt.getLabel(), arr_label);
        this.acceptAnnotations(methodVisitor0);
    }

    @Override  // org.objectweb.asm.tree.AbstractInsnNode
    public AbstractInsnNode clone(Map map0) {
    }

    @Override  // org.objectweb.asm.tree.AbstractInsnNode
    public int getType() {
    }
}

