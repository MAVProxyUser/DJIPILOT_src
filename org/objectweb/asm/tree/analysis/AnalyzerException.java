package org.objectweb.asm.tree.analysis;

import org.objectweb.asm.tree.AbstractInsnNode;

public class AnalyzerException extends Exception {
    public final AbstractInsnNode node;

    public AnalyzerException(AbstractInsnNode abstractInsnNode0, String s) {
    }

    public AnalyzerException(AbstractInsnNode abstractInsnNode0, String s, Object object0, Value value0) {
    }

    public AnalyzerException(AbstractInsnNode abstractInsnNode0, String s, Throwable throwable0) {
    }
}

