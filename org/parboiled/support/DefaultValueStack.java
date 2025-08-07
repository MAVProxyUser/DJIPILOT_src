package org.parboiled.support;

import java.util.Iterator;
import org.parboiled.common.Preconditions;

public class DefaultValueStack implements ValueStack {
    public static class Element {
        protected final Element tail;
        protected final Object value;

        protected Element(Object object0, Element defaultValueStack$Element0) {
        }
    }

    protected Element head;
    protected Object tempValue;

    public DefaultValueStack() {
    }

    public DefaultValueStack(Iterable iterable0) {
    }

    @Override  // org.parboiled.support.ValueStack
    public void clear() {
        this.head = null;
    }

    @Override  // org.parboiled.support.ValueStack
    public void dup() {
        this.push(this.peek());
    }

    @Override  // org.parboiled.support.ValueStack
    public boolean isEmpty() {
    }

    private static boolean isSizeGTE(int v, Element defaultValueStack$Element0) {
    }

    @Override
    public Iterator iterator() {

        class org.parboiled.support.DefaultValueStack.1 implements Iterator {
            private Element next;

            org.parboiled.support.DefaultValueStack.1(DefaultValueStack defaultValueStack0) {
            }

            @Override
            public boolean hasNext() {
            }

            @Override
            public Object next() {
            }

            @Override
            public void remove() {
            }
        }

    }

    private static Object peek(int v, Element defaultValueStack$Element0) {
        Preconditions.checkArgument(defaultValueStack$Element0 != null, "Cannot peek beyond the bottom of the stack");
        if(v == 0) {
            return defaultValueStack$Element0.value;
        }
        if(v > 0) {
            return DefaultValueStack.peek(v - 1, defaultValueStack$Element0.tail);
        }
        throw new IllegalArgumentException("Argument \'down\' must not be negative");
    }

    @Override  // org.parboiled.support.ValueStack
    public Object peek() {
    }

    @Override  // org.parboiled.support.ValueStack
    public Object peek(int v) {
    }

    private static Element poke(int v, Object object0, Element defaultValueStack$Element0) {
    }

    @Override  // org.parboiled.support.ValueStack
    public void poke(int v, Object object0) {
    }

    @Override  // org.parboiled.support.ValueStack
    public void poke(Object object0) {
    }

    private Element pop(int v, Element defaultValueStack$Element0) {
    }

    @Override  // org.parboiled.support.ValueStack
    public Object pop() {
        return this.pop(0);
    }

    @Override  // org.parboiled.support.ValueStack
    public Object pop(int v) {
    }

    private static Element push(int v, Object object0, Element defaultValueStack$Element0) {
    }

    @Override  // org.parboiled.support.ValueStack
    public void push(int v, Object object0) {
    }

    @Override  // org.parboiled.support.ValueStack
    public void push(Object object0) {
    }

    @Override  // org.parboiled.support.ValueStack
    public void pushAll(Iterable iterable0) {
    }

    @Override  // org.parboiled.support.ValueStack
    public void pushAll(Object object0, Object[] arr_object) {
    }

    @Override  // org.parboiled.support.ValueStack
    public void restoreSnapshot(Object object0) {
    }

    @Override  // org.parboiled.support.ValueStack
    public int size() {
    }

    @Override  // org.parboiled.support.ValueStack
    public void swap() {
    }

    @Override  // org.parboiled.support.ValueStack
    public void swap3() {
    }

    @Override  // org.parboiled.support.ValueStack
    public void swap4() {
    }

    @Override  // org.parboiled.support.ValueStack
    public void swap5() {
    }

    @Override  // org.parboiled.support.ValueStack
    public void swap6() {
    }

    @Override  // org.parboiled.support.ValueStack
    public Object takeSnapshot() {
    }
}

