package kotlin.jvm.internal;

import java.io.Serializable;

public abstract class Lambda implements Serializable, FunctionBase {
    private final int arity;

    public Lambda(int v) {
    }

    @Override  // kotlin.jvm.internal.FunctionBase
    public int getArity() {
    }

    @Override
    public String toString() {
    }
}

