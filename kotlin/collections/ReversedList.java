package kotlin.collections;

import java.util.List;

final class ReversedList extends AbstractMutableList {
    private final List nxd;

    public ReversedList(List list0) {
    }

    @Override  // kotlin.collections.AbstractMutableList
    public void add(int v, Object object0) {
        int v1 = CollectionsKt__ReversedViewsKt.Wwwww(this, v);
        this.nxd.add(v1, object0);
    }

    @Override
    public void clear() {
    }

    @Override
    public Object get(int v) {
    }

    @Override  // kotlin.collections.AbstractMutableList
    public int getSize() {
    }

    @Override  // kotlin.collections.AbstractMutableList
    public Object removeAt(int v) {
    }

    @Override  // kotlin.collections.AbstractMutableList
    public Object set(int v, Object object0) {
        int v1 = CollectionsKt__ReversedViewsKt.Wwwwww(this, v);
        return this.nxd.set(v1, object0);
    }
}

