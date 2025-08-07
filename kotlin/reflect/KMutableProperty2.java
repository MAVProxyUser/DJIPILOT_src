package kotlin.reflect;

import kotlin.jvm.functions.Function3;

public interface KMutableProperty2 extends KMutableProperty, KProperty2 {
    public interface Setter extends Function3, kotlin.reflect.KMutableProperty.Setter {
    }

    Setter getSetter();

    void set(Object arg1, Object arg2, Object arg3);
}

