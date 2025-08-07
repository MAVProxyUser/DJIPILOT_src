package kotlin.properties;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

public abstract class ObservableProperty implements ReadWriteProperty {
    private Object value;

    public ObservableProperty(Object object0) {
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KProperty kProperty0, Object object0, Object object1) {
    }

    @Override  // kotlin.properties.ReadWriteProperty
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, KProperty kProperty0) {
    }

    @Override  // kotlin.properties.ReadWriteProperty
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, KProperty kProperty0, Object object1) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KProperty kProperty0, Object object0, Object object1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(kProperty0, "property");
    }
}

