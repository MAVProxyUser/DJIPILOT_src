package kotlin.jvm.internal;

import kotlin.reflect.KCallable;
import kotlin.reflect.KProperty.Getter;
import kotlin.reflect.KProperty1;

public abstract class PropertyReference1 extends PropertyReference implements KProperty1 {
    public PropertyReference1() {
    }

    public PropertyReference1(Object object0) {
    }

    public PropertyReference1(Object object0, Class class0, String s, String s1, int v) {
    }

    @Override  // kotlin.jvm.internal.CallableReference
    protected KCallable eqr() {
    }

    @Override  // kotlin.reflect.KProperty1
    public Object getDelegate(Object object0) {
    }

    @Override  // kotlin.reflect.KProperty
    public Getter getGetter() {
    }

    @Override  // kotlin.reflect.KProperty1
    public kotlin.reflect.KProperty1.Getter getGetter() {
        return ((KProperty1)this.erB()).getGetter();
    }

    @Override  // kotlin.jvm.functions.Function1
    public Object invoke(Object object0) {
    }
}

