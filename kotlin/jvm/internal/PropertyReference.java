package kotlin.jvm.internal;

import kotlin.reflect.KCallable;
import kotlin.reflect.KProperty;

public abstract class PropertyReference extends CallableReference implements KProperty {
    public PropertyReference() {
    }

    public PropertyReference(Object object0) {
    }

    public PropertyReference(Object object0, Class class0, String s, String s1, int v) {
    }

    @Override  // kotlin.jvm.internal.CallableReference
    protected KCallable eqs() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    protected KProperty erB() {
    }

    @Override
    public int hashCode() {
    }

    @Override  // kotlin.reflect.KProperty
    public boolean isConst() {
        return this.erB().isConst();
    }

    @Override  // kotlin.reflect.KProperty
    public boolean isLateinit() {
    }

    @Override
    public String toString() {
    }
}

