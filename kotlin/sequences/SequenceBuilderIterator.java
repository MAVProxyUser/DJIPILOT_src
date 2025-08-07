package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.markers.KMappedMarker;

final class SequenceBuilderIterator extends SequenceScope implements Iterator, Continuation, KMappedMarker {
    private Iterator nBm;
    private Continuation nBn;
    private Object nsS;
    private int state;

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Continuation continuation0) {
    }

    @Override  // kotlin.sequences.SequenceScope
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Continuation continuation0) {
    }

    @Override  // kotlin.sequences.SequenceScope
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterator iterator0, Continuation continuation0) {
        if(!iterator0.hasNext()) {
            return Unit.nwa;
        }
        this.nBm = iterator0;
        this.state = 2;
        this.nBn = continuation0;
        Object object0 = IntrinsicsKt.epT();
        if(object0 == IntrinsicsKt.epT()) {
            DebugProbesKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(continuation0);
        }
        return object0 == IntrinsicsKt.epT() ? object0 : Unit.nwa;
    }

    public final Continuation etf() {
    }

    private final Object etg() {
        if(this.hasNext()) {
            return this.next();
        }
        throw new NoSuchElementException();
    }

    private final Throwable eth() {
    }

    @Override  // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }

    @Override
    public boolean hasNext() {
    }

    @Override
    public Object next() {
    }

    @Override
    public void remove() {
    }

    @Override  // kotlin.coroutines.Continuation
    public void resumeWith(Object object0) {
    }
}

