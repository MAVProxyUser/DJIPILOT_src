package kotlin.ranges;

import java.util.Iterator;
import kotlin.collections.LongIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.markers.KMappedMarker;

public class LongProgression implements Iterable, KMappedMarker {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }

        public final LongProgression Wwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
        }
    }

    private final long nAi;
    private final long nAj;
    private final long nAk;
    public static final Companion nAl;

    static {
        LongProgression.nAl = new Companion(null);
    }

    public LongProgression(long v, long v1, long v2) {
    }

    @Override
    public boolean equals(Object object0) {
        return ((object0 instanceof LongProgression)) && ((this.isEmpty()) && (((LongProgression)object0).isEmpty()) || this.nAi == ((LongProgression)object0).nAi && this.nAj == ((LongProgression)object0).nAj && this.nAk == ((LongProgression)object0).nAk);
    }

    public final long esh() {
    }

    public final long esi() {
    }

    public final long esj() {
    }

    public LongIterator esk() {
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
        long v;
        StringBuilder stringBuilder0;
        if(Long.compare(this.nAk, 0L) > 0) {
            stringBuilder0 = new StringBuilder();
            stringBuilder0.append(this.nAi);
            stringBuilder0.append("..");
            stringBuilder0.append(this.nAj);
            stringBuilder0.append(" step ");
            v = this.nAk;
        }
        else {
            stringBuilder0 = new StringBuilder();
            stringBuilder0.append(this.nAi);
            stringBuilder0.append(" downTo ");
            stringBuilder0.append(this.nAj);
            stringBuilder0.append(" step ");
            v = -this.nAk;
        }
        stringBuilder0.append(v);
        return stringBuilder0.toString();
    }
}

