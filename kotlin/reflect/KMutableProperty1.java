package kotlin.reflect;

import kotlin.jvm.functions.Function2;

public interface KMutableProperty1 extends KMutableProperty, KProperty1 {
    public interface Setter extends Function2, kotlin.reflect.KMutableProperty.Setter {
    }

    Setter getSetter();

    void set(Object arg1, Object arg2);
}

