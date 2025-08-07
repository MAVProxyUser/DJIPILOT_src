package kotlin.jvm.internal;

import java.io.Serializable;
import kotlin.reflect.KDeclarationContainer;

public class AdaptedFunctionReference implements Serializable, FunctionBase {
    private final int arity;
    private final int flags;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private final String signature;

    public AdaptedFunctionReference(int v, Class class0, String s, String s1, int v1) {
    }

    public AdaptedFunctionReference(int v, Object object0, Class class0, String s, String s1, int v1) {
        this.receiver = object0;
        this.owner = class0;
        this.name = s;
        this.signature = s1;
        this.isTopLevel = (v1 & 1) == 1;
        this.arity = v;
        this.flags = v1 >> 1;
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // kotlin.jvm.internal.FunctionBase
    public int getArity() {
    }

    public KDeclarationContainer getOwner() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

