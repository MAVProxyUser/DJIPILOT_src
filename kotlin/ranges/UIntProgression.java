package kotlin.ranges;

import java.util.Iterator;
import kotlin.collections.UIntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.markers.KMappedMarker;

public class UIntProgression implements Iterable, KMappedMarker {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }

        public final UIntProgression O000(int v, int v1, int v2) {
            return new UIntProgression(v, v1, v2, null);
        }
    }

    private final int eXn;
    private final int first;
    private final int last;
    public static final Companion nAq;

    static {
    }

    private UIntProgression(int v, int v1, int v2) {
    }

    public UIntProgression(int v, int v1, int v2, DefaultConstructorMarker defaultConstructorMarker0) {
    }

    public UIntIterator eop() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public final int esp() {
    }

    public final int esq() {
    }

    public final int getStep() {
        return this.eXn;
    }

    @Override
    public int hashCode() {
    }

    public boolean isEmpty() {
    }

    @Override
    public Iterator iterator() {
        return this.eop();
    }

    @Override
    public String toString() {
    }
}

