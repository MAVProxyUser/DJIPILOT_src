package kotlin.reflect;

import kotlin.jvm.functions.Function2;

public interface KProperty2 extends Function2, KProperty {
    public interface Getter extends Function2, kotlin.reflect.KProperty.Getter {
    }

    Object get(Object arg1, Object arg2);

    Object getDelegate(Object arg1, Object arg2);

    Getter getGetter();
}

