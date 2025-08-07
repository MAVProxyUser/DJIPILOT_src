package kotlin.reflect;

import kotlin.jvm.functions.Function1;

public interface KMutableProperty0 extends KMutableProperty, KProperty0 {
    public interface Setter extends Function1, kotlin.reflect.KMutableProperty.Setter {
    }

    Setter getSetter();

    void set(Object arg1);
}

