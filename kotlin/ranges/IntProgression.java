package kotlin.ranges;

import java.util.Iterator;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.markers.KMappedMarker;

public class IntProgression implements Iterable, KMappedMarker {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }

        public final IntProgression O00000(int v, int v1, int v2) {
        }
    }

    private final int eXn;
    private final int first;
    private final int last;
    public static final Companion nAf;

    static {
    }

    public IntProgression(int v, int v1, int v2) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public IntIterator esc() {
    }

    public final int getFirst() {
    }

    public final int getLast() {
    }

    public final int getStep() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isEmpty() {
    }

    @Override
    public Iterator iterator() {
    }

    @Override
    public String toString() {
        int v;
        StringBuilder stringBuilder0;
        if(this.eXn > 0) {
            stringBuilder0 = new StringBuilder();
            stringBuilder0.append(this.first);
            stringBuilder0.append("..");
            stringBuilder0.append(this.last);
            stringBuilder0.append(" step ");
            v = this.eXn;
        }
        else {
            stringBuilder0 = new StringBuilder();
            stringBuilder0.append(this.first);
            stringBuilder0.append(" downTo ");
            stringBuilder0.append(this.last);
            stringBuilder0.append(" step ");
            v = -this.eXn;
        }
        stringBuilder0.append(v);
        return stringBuilder0.toString();
    }
}

