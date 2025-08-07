package kotlin.collections;

import java.util.List;
import java.util.RandomAccess;
import kotlin.jvm.internal.Intrinsics;

public final class MovingSubList extends AbstractList implements RandomAccess {
    private int _size;
    private int fromIndex;
    private final List list;

    public MovingSubList(List list0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(list0, "list");
        super();
        this.list = list0;
    }

    public final void ef(int v, int v1) {
    }

    @Override  // kotlin.collections.AbstractList
    public Object get(int v) {
    }

    @Override  // kotlin.collections.AbstractList
    public int getSize() {
    }
}

