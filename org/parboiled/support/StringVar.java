package org.parboiled.support;

public class StringVar extends Var {
    public StringVar() {
    }

    public StringVar(String s) {
    }

    public boolean append(char c) {
    }

    public boolean append(String s) {
    }

    public StringVar appended(char c) {
        this.append(c);
        return this;
    }

    public StringVar appended(String s) {
    }

    public boolean isEmpty() {
    }
}

