package kotlin.jvm.internal;

import kotlin.reflect.KCallable;
import kotlin.reflect.KFunction;

public class FunctionReference extends CallableReference implements FunctionBase, KFunction {
    private final int arity;
    private final int flags;

    public FunctionReference(int v) {
        this(v, FunctionReference.NO_RECEIVER, null, null, null, 0);
    }

    public FunctionReference(int v, Object object0) {
    }

    public FunctionReference(int v, Object object0, Class class0, String s, String s1, int v1) {
    }

    @Override  // kotlin.jvm.internal.CallableReference
    protected KCallable eqr() {
        return Reflection.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    @Override  // kotlin.jvm.internal.CallableReference
    protected KCallable eqs() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    protected KFunction ern() {
    }

    @Override  // kotlin.jvm.internal.FunctionBase
    public int getArity() {
    }

    @Override
    public int hashCode() {
    }

    @Override  // kotlin.reflect.KFunction
    public boolean isExternal() {
        return this.ern().isExternal();
    }

    @Override  // kotlin.reflect.KFunction
    public boolean isInfix() {
    }

    @Override  // kotlin.reflect.KFunction
    public boolean isInline() {
    }

    @Override  // kotlin.reflect.KFunction
    public boolean isOperator() {
    }

    @Override  // kotlin.jvm.internal.CallableReference, kotlin.reflect.KFunction
    public boolean isSuspend() {
        return this.ern().isSuspend();
    }

    @Override
    public String toString() {
    }
}

