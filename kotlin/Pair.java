package kotlin;

import java.io.Serializable;

public final class Pair implements Serializable {
    private final Object first;
    private final Object second;

    public Pair(Object object0, Object object1) {
    }

    public final Object component1() {
        return this.first;
    }

    public final Object component2() {
    }

    public final Pair copy(Object object0, Object object1) {
    }

    public static Pair copy$default(Pair pair0, Object object0, Object object1, int v, Object object2) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public final Object getFirst() {
    }

    public final Object getSecond() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.first == null ? 0 : this.first.hashCode();
        Object object0 = this.second;
        if(object0 != null) {
            v = object0.hashCode();
        }
        return v1 * 0x1F + v;
    }

    @Override
    public String toString() {
        return '(' + this.first + ", " + this.second + ')';
    }
}

