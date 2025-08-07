package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

public final class GeneratorSequence.iterator.1 implements Iterator, KMappedMarker {
    private Object nAS;
    private int nAW;
    final GeneratorSequence nBe;

    GeneratorSequence.iterator.1(GeneratorSequence generatorSequence0) {
        this.nBe = generatorSequence0;
        super();
        this.nAW = -2;
    }

    public final void YR(int v) {
    }

    public final Object esY() {
    }

    public final int esZ() {
        return this.nAW;
    }

    private final void eta() {
        Object object0;
        if(this.nAW == -2) {
            object0 = this.nBe.nBc.invoke();
        }
        else {
            Object object1 = this.nAS;
            Intrinsics.checkNotNull(object1);
            object0 = this.nBe.nBd.invoke(object1);
        }
        this.nAS = object0;
        this.nAW = this.nAS == null ? 0 : 1;
    }

    @Override
    public boolean hasNext() {
    }

    public final void ho(Object object0) {
    }

    @Override
    public Object next() {
    }

    @Override
    public void remove() {
    }
}

