package kotlin.jvm.internal;

import kotlin.reflect.KDeclarationContainer;

public class MutablePropertyReference0Impl extends MutablePropertyReference0 {
    public MutablePropertyReference0Impl(Class class0, String s, String s1, int v) {
    }

    public MutablePropertyReference0Impl(Object object0, Class class0, String s, String s1, int v) {
    }

    public MutablePropertyReference0Impl(KDeclarationContainer kDeclarationContainer0, String s, String s1) {
    }

    @Override  // kotlin.reflect.KProperty0
    public Object get() {
    }

    @Override  // kotlin.reflect.KMutableProperty0
    public void set(Object object0) {
        this.getSetter().call(new Object[]{object0});
    }
}

