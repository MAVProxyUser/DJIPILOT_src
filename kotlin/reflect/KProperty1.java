package kotlin.reflect;

import kotlin.jvm.functions.Function1;

public interface KProperty1 extends Function1, KProperty {
    public interface Getter extends Function1, kotlin.reflect.KProperty.Getter {
    }

    Object get(Object arg1);

    Object getDelegate(Object arg1);

    Getter getGetter();
}

