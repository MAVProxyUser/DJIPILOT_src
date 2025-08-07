package org.parboiled;

import org.parboiled.support.IndexRange;
import org.parboiled.support.Position;

public abstract class BaseActions implements ContextAware {
    private Context context;

    private void check() {
    }

    public Character currentChar() {
        this.check();
        return Character.valueOf(this.context.getCurrentChar());
    }

    public int currentIndex() {
        this.check();
        return this.context.getCurrentIndex();
    }

    public boolean drop() {
    }

    public boolean drop(int v) {
    }

    public boolean dup() {
    }

    public Context getContext() {
        return this.context;
    }

    public boolean hasError() {
    }

    public boolean inPredicate() {
    }

    public String match() {
    }

    public int matchEnd() {
    }

    public int matchLength() {
    }

    public String matchOrDefault(String s) {
    }

    public IndexRange matchRange() {
    }

    public int matchStart() {
    }

    public char matchedChar() {
    }

    public boolean nodeSuppressed() {
    }

    public Object peek() {
    }

    public Object peek(int v) {
        this.check();
        return this.context.getValueStack().peek(v);
    }

    public boolean poke(int v, Object object0) {
    }

    public boolean poke(Object object0) {
    }

    public Object pop() {
    }

    public Object pop(int v) {
    }

    public Position position() {
    }

    public boolean push(int v, Object object0) {
    }

    public boolean push(Object object0) {
    }

    public boolean pushAll(Object object0, Object[] arr_object) {
    }

    @Override  // org.parboiled.ContextAware
    public void setContext(Context context0) {
    }

    public boolean swap() {
    }

    public boolean swap3() {
    }

    public boolean swap4() {
    }

    public boolean swap5() {
    }

    public boolean swap6() {
    }
}

