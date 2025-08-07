package kotlin.properties;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

final class NotNullVar implements ReadWriteProperty {
    private Object value;

    @Override  // kotlin.properties.ReadWriteProperty
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, KProperty kProperty0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(kProperty0, "property");
        Object object1 = this.value;
        if(object1 != null) {
            return object1;
        }
        throw new IllegalStateException("Property " + kProperty0.getName() + " should be initialized before get.");
    }

    @Override  // kotlin.properties.ReadWriteProperty
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, KProperty kProperty0, Object object1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(kProperty0, "property");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(object1, "value");
        this.value = object1;
    }
}

