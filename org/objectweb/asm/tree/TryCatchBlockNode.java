package org.objectweb.asm.tree;

import java.util.List;
import org.objectweb.asm.MethodVisitor;

public class TryCatchBlockNode {
    public LabelNode end;
    public LabelNode handler;
    public List invisibleTypeAnnotations;
    public LabelNode start;
    public String type;
    public List visibleTypeAnnotations;

    public TryCatchBlockNode(LabelNode labelNode0, LabelNode labelNode1, LabelNode labelNode2, String s) {
    }

    public void accept(MethodVisitor methodVisitor0) {
    }

    public void updateIndex(int v) {
    }
}

