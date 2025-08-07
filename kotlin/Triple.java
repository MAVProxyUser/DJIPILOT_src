package kotlin;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class Triple implements Serializable {
    private final Object first;
    private final Object second;
    private final Object third;

    public Triple(Object object0, Object object1, Object object2) {
    }

    public final Object component1() {
    }

    public final Object component2() {
    }

    public final Object component3() {
    }

    public final Triple copy(Object object0, Object object1, Object object2) {
    }

    public static Triple copy$default(Triple triple0, Object object0, Object object1, Object object2, int v, Object object3) {
        if((v & 1) != 0) {
            object0 = triple0.first;
        }
        if((v & 2) != 0) {
            object1 = triple0.second;
        }
        if((v & 4) != 0) {
            object2 = triple0.third;
        }
        return triple0.copy(object0, object1, object2);
    }

    @Override
    public boolean equals(Object object0) {
        return this == object0 || ((object0 instanceof Triple)) && (Intrinsics.areEqual(this.first, ((Triple)object0).first)) && (Intrinsics.areEqual(this.second, ((Triple)object0).second)) && (Intrinsics.areEqual(this.third, ((Triple)object0).third));
    }

    public final Object getFirst() {
    }

    public final Object getSecond() {
        return this.second;
    }

    public final Object getThird() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

