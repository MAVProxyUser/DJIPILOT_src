package org.objectweb.asm.tree.analysis;

import org.objectweb.asm.tree.AbstractInsnNode;

public class Frame {
    private int locals;
    private Value returnValue;
    private int top;
    private Value[] values;

    public Frame(int v, int v1) {
    }

    public Frame(Frame frame0) {
        this(frame0.locals, frame0.values.length - frame0.locals);
        this.init(frame0);
    }

    public void clearStack() {
    }

    public void execute(AbstractInsnNode abstractInsnNode0, Interpreter interpreter0) throws AnalyzerException {
    }

    public Value getLocal(int v) throws IndexOutOfBoundsException {
    }

    public int getLocals() {
    }

    public int getMaxStackSize() {
    }

    public Value getStack(int v) throws IndexOutOfBoundsException {
    }

    public int getStackSize() {
    }

    public Frame init(Frame frame0) {
    }

    public boolean merge(Frame frame0, Interpreter interpreter0) throws AnalyzerException {
    }

    public boolean merge(Frame frame0, boolean[] arr_z) {
    }

    public Value pop() throws IndexOutOfBoundsException {
    }

    public void push(Value value0) throws IndexOutOfBoundsException {
    }

    public void setLocal(int v, Value value0) throws IndexOutOfBoundsException {
        if(v < this.locals) {
            this.values[v] = value0;
            return;
        }
        throw new IndexOutOfBoundsException("Trying to access an inexistant local variable " + v);
    }

    public void setReturn(Value value0) {
    }

    @Override
    public String toString() {
    }
}

