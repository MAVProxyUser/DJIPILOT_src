package kotlin.ranges;

import java.util.Iterator;
import kotlin.UnsignedKt;
import kotlin.collections.ULongIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.markers.KMappedMarker;

public class ULongProgression implements Iterable, KMappedMarker {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }

        public final ULongProgression Wwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
        }
    }

    private final long nAi;
    private final long nAj;
    private final long nAk;
    public static final Companion nAt;

    static {
    }

    private ULongProgression(long v, long v1, long v2) {
    }

    public ULongProgression(long v, long v1, long v2, DefaultConstructorMarker defaultConstructorMarker0) {
    }

    public ULongIterator eou() {
        return new ULongProgressionIterator(this.nAi, this.nAj, this.nAk, null);
    }

    @Override
    public boolean equals(Object object0) {
    }

    public final long esj() {
    }

    public final long esv() {
    }

    public final long esw() {
        return this.nAj;
    }

    @Override
    public int hashCode() {
    }

    public boolean isEmpty() {
        int v = UnsignedKt.Kkkkkkkkkkkkkkkkkkkkkk(this.nAi, this.nAj);
        return Long.compare(this.nAk, 0L) > 0 ? v > 0 : v < 0;
    }

    @Override
    public Iterator iterator() {
    }

    @Override
    public String toString() {
    }
}

