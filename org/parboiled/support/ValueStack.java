package org.parboiled.support;

public interface ValueStack extends Iterable {
    void clear();

    void dup();

    boolean isEmpty();

    Object peek();

    Object peek(int arg1);

    void poke(int arg1, Object arg2);

    void poke(Object arg1);

    Object pop();

    Object pop(int arg1);

    void push(int arg1, Object arg2);

    void push(Object arg1);

    void pushAll(Iterable arg1);

    void pushAll(Object arg1, Object[] arg2);

    void restoreSnapshot(Object arg1);

    int size();

    void swap();

    void swap3();

    void swap4();

    void swap5();

    void swap6();

    Object takeSnapshot();
}

