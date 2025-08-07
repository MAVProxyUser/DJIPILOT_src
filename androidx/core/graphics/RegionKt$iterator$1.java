package androidx.core.graphics;

import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.RegionIterator;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

public final class RegionKt.iterator.1 implements Iterator, KMappedMarker {
    private final RegionIterator Rq;
    private boolean Rr;
    final Region Rs;
    private final Rect rect;

    RegionKt.iterator.1(Region region0) {
        this.Rs = region0;
        super();
        this.Rq = new RegionIterator(this.Rs);
        this.rect = new Rect();
        this.Rr = this.Rq.next(this.rect);
    }

    public Rect gh() {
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
}

