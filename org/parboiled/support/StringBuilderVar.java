package org.parboiled.support;

public class StringBuilderVar extends Var {
    public StringBuilderVar() {
    }

    public StringBuilderVar(StringBuilder stringBuilder0) {
    }

    public boolean append(char c) {
    }

    public boolean append(String s) {
    }

    public StringBuilderVar appended(char c) {
    }

    public StringBuilderVar appended(String s) {
        this.append(s);
        return this;
    }

    public boolean clearContents() {
    }

    public StringBuilderVar contentsCleared() {
    }

    public char[] getChars() {
    }

    public String getString() {
    }

    public boolean isEmpty() {
    }
}

