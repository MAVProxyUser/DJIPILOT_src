package kotlin.collections;

import java.util.AbstractList;
import java.util.List;
import kotlin.jvm.internal.markers.KMutableList;

public abstract class AbstractMutableList extends AbstractList implements List, KMutableList {
    @Override
    public abstract void add(int arg1, Object arg2);

    public abstract int getSize();

    @Override
    public final Object remove(int v) {
    }

    public abstract Object removeAt(int arg1);

    @Override
    public abstract Object set(int arg1, Object arg2);

    @Override
    public final int size() {
    }
}

