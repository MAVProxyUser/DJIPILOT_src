package org.parboiled.support;

import org.parboiled.common.ConsoleSink;
import org.parboiled.common.Sink;

public class DebuggingValueStack extends DefaultValueStack {
    public final Sink log;

    public DebuggingValueStack() {
        this(new ConsoleSink());
    }

    public DebuggingValueStack(Iterable iterable0) {
    }

    public DebuggingValueStack(Iterable iterable0, Sink sink0) {
    }

    public DebuggingValueStack(Sink sink0) {
    }

    @Override  // org.parboiled.support.DefaultValueStack
    public void clear() {
    }

    protected void log(String s) {
    }

    @Override  // org.parboiled.support.DefaultValueStack
    public void poke(int v, Object object0) {
    }

    @Override  // org.parboiled.support.DefaultValueStack
    public Object pop(int v) {
    }

    @Override  // org.parboiled.support.DefaultValueStack
    public void push(int v, Object object0) {
    }

    @Override  // org.parboiled.support.DefaultValueStack
    public void push(Object object0) {
    }

    @Override  // org.parboiled.support.DefaultValueStack
    public void restoreSnapshot(Object object0) {
    }

    @Override  // org.parboiled.support.DefaultValueStack
    public void swap() {
    }

    @Override  // org.parboiled.support.DefaultValueStack
    public void swap3() {
    }

    @Override  // org.parboiled.support.DefaultValueStack
    public void swap4() {
    }

    @Override  // org.parboiled.support.DefaultValueStack
    public void swap5() {
    }

    @Override  // org.parboiled.support.DefaultValueStack
    public void swap6() {
    }
}

