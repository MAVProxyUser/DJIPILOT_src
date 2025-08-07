package kotlin.reflect;

import kotlin.jvm.functions.Function0;

public interface KProperty0 extends Function0, KProperty {
    public interface Getter extends Function0, kotlin.reflect.KProperty.Getter {
    }

    Object get();

    Object getDelegate();

    Getter getGetter();
}

