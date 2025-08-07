package kotlin.collections.builders;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.AbstractMutableSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableSet;

public final class SetBuilder extends AbstractMutableSet implements Set, KMutableSet {
    private final MapBuilder nxG;

    public SetBuilder() {
    }

    public SetBuilder(int v) {
    }

    public SetBuilder(MapBuilder mapBuilder0) {
    }

    @Override  // kotlin.collections.AbstractMutableSet
    public boolean add(Object object0) {
        return this.nxG.gD(object0) >= 0;
    }

    @Override
    public boolean addAll(Collection collection0) {
    }

    @Override
    public void clear() {
    }

    @Override
    public boolean contains(Object object0) {
        return this.nxG.containsKey(object0);
    }

    public final Set ctw() {
        this.nxG.cMM();
        return this;
    }

    @Override  // kotlin.collections.AbstractMutableSet
    public int getSize() {
    }

    @Override
    public boolean isEmpty() {
    }

    @Override
    public Iterator iterator() {
    }

    @Override
    public boolean remove(Object object0) {
    }

    @Override
    public boolean removeAll(Collection collection0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "elements");
        this.nxG.epv();
        return super.removeAll(collection0);
    }

    @Override
    public boolean retainAll(Collection collection0) {
    }
}

