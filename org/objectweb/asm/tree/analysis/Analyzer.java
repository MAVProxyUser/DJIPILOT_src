package org.objectweb.asm.tree.analysis;

import java.util.List;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TryCatchBlockNode;

public class Analyzer implements Opcodes {
    private Frame[] frames;
    private List[] handlers;
    private InsnList insns;
    private final Interpreter interpreter;
    private int n;
    private int[] queue;
    private boolean[] queued;
    private Subroutine[] subroutines;
    private int top;

    public Analyzer(Interpreter interpreter0) {
    }

    public Frame[] analyze(String s, MethodNode methodNode0) throws AnalyzerException {
    }

    private void findSubroutine(int v, Subroutine subroutine0, List list0) throws AnalyzerException {
    }

    public Frame[] getFrames() {
    }

    public List getHandlers(int v) {
    }

    protected void init(String s, MethodNode methodNode0) throws AnalyzerException {
    }

    private void merge(int v, Frame frame0, Frame frame1, Subroutine subroutine0, boolean[] arr_z) throws AnalyzerException {
    }

    private void merge(int v, Frame frame0, Subroutine subroutine0) throws AnalyzerException {
    }

    protected void newControlFlowEdge(int v, int v1) {
    }

    protected boolean newControlFlowExceptionEdge(int v, int v1) {
    }

    protected boolean newControlFlowExceptionEdge(int v, TryCatchBlockNode tryCatchBlockNode0) {
    }

    protected Frame newFrame(int v, int v1) {
        return new Frame(v, v1);
    }

    protected Frame newFrame(Frame frame0) {
    }
}

