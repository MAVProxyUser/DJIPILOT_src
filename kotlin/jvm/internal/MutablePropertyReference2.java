package kotlin.jvm.internal;

import kotlin.reflect.KCallable;
import kotlin.reflect.KMutableProperty.Setter;
import kotlin.reflect.KMutableProperty2;
import kotlin.reflect.KProperty.Getter;

public abstract class MutablePropertyReference2 extends MutablePropertyReference implements KMutableProperty2 {
    public MutablePropertyReference2() {
    }

    public MutablePropertyReference2(Class class0, String s, String s1, int v) {
    }

    @Override  // kotlin.jvm.internal.CallableReference
    protected KCallable eqr() {
        return Reflection.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    @Override  // kotlin.reflect.KProperty2
    public Object getDelegate(Object object0, Object object1) {
    }

    @Override  // kotlin.reflect.KProperty
    public Getter getGetter() {
        return this.getGetter();
    }

    @Override  // kotlin.reflect.KProperty2
    public kotlin.reflect.KProperty2.Getter getGetter() {
    }

    @Override  // kotlin.reflect.KMutableProperty
    public Setter getSetter() {
        return this.getSetter();
    }

    @Override  // kotlin.reflect.KMutableProperty2
    public kotlin.reflect.KMutableProperty2.Setter getSetter() {
        return ((KMutableProperty2)this.erB()).getSetter();
    }

    @Override  // kotlin.jvm.functions.Function2
    public Object invoke(Object object0, Object object1) {
    }
}

