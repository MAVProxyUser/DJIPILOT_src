package org.parboiled.transform;

abstract class BaseGroupClass {
    public final String name;

    protected BaseGroupClass(String s) {
    }

    @Override
    public String toString() {
        return this.name;
    }
}

