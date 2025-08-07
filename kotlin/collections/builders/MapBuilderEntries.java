package kotlin.collections.builders;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;
import kotlin.collections.AbstractMutableSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableSet;

public final class MapBuilderEntries extends AbstractMutableSet implements Set, KMutableSet {
    private final MapBuilder nxG;

    public MapBuilderEntries(MapBuilder mapBuilder0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwww(Map.Entry map$Entry0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwww(Map.Entry map$Entry0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(map$Entry0, "element");
        return this.nxG.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(map$Entry0);
    }

    @Override  // kotlin.collections.AbstractMutableSet
    public boolean add(Object object0) {
    }

    public boolean add(Map.Entry map$Entry0) {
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
    public final boolean contains(Object object0) {
    }

    @Override
    public boolean containsAll(Collection collection0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "elements");
        return this.nxG.Illllllllllllllllllllllllllll(collection0);
    }

    public final MapBuilder epG() {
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
    public final boolean remove(Object object0) {
    }

    @Override
    public boolean removeAll(Collection collection0) {
    }

    @Override
    public boolean retainAll(Collection collection0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "elements");
        this.nxG.epv();
        return super.retainAll(collection0);
    }
}

