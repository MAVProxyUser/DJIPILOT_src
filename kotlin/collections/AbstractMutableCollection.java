package kotlin.collections;

import java.util.AbstractCollection;
import java.util.Collection;
import kotlin.jvm.internal.markers.KMutableCollection;

public abstract class AbstractMutableCollection extends AbstractCollection implements Collection, KMutableCollection {
    @Override
    public abstract boolean add(Object arg1);

    public abstract int getSize();

    @Override
    public final int size() {
    }
}

