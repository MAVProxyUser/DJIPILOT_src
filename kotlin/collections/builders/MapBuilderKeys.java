package kotlin.collections.builders;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.AbstractMutableSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableSet;

public final class MapBuilderKeys extends AbstractMutableSet implements Set, KMutableSet {
    private final MapBuilder nxG;

    public MapBuilderKeys(MapBuilder mapBuilder0) {
    }

    @Override  // kotlin.collections.AbstractMutableSet
    public boolean add(Object object0) {
    }

    @Override
    public boolean addAll(Collection collection0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "elements");
        throw new UnsupportedOperationException();
    }

    @Override
    public void clear() {
    }

    @Override
    public boolean contains(Object object0) {
    }

    @Override  // kotlin.collections.AbstractMutableSet
    public int getSize() {
        return this.nxG.size();
    }

    @Override
    public boolean isEmpty() {
    }

    @Override
    public Iterator iterator() {
    }

    @Override
    public boolean remove(Object object0) {
        return this.nxG.gE(object0) >= 0;
    }

    @Override
    public boolean removeAll(Collection collection0) {
    }

    @Override
    public boolean retainAll(Collection collection0) {
    }
}

