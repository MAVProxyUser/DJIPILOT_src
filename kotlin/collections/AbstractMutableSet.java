package kotlin.collections;

import java.util.AbstractSet;
import java.util.Set;
import kotlin.jvm.internal.markers.KMutableSet;

public abstract class AbstractMutableSet extends AbstractSet implements Set, KMutableSet {
    @Override
    public abstract boolean add(Object arg1);

    public abstract int getSize();

    @Override
    public final int size() {
    }
}

