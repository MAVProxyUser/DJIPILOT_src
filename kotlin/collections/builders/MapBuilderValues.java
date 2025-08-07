package kotlin.collections.builders;

import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.AbstractMutableCollection;
import kotlin.jvm.internal.markers.KMutableCollection;

public final class MapBuilderValues extends AbstractMutableCollection implements Collection, KMutableCollection {
    private final MapBuilder nxG;

    public MapBuilderValues(MapBuilder mapBuilder0) {
    }

    @Override  // kotlin.collections.AbstractMutableCollection
    public boolean add(Object object0) {
    }

    @Override
    public boolean addAll(Collection collection0) {
    }

    @Override
    public void clear() {
        this.nxG.clear();
    }

    @Override
    public boolean contains(Object object0) {
    }

    public final MapBuilder epG() {
        return this.nxG;
    }

    @Override  // kotlin.collections.AbstractMutableCollection
    public int getSize() {
    }

    @Override
    public boolean isEmpty() {
    }

    @Override
    public Iterator iterator() {
        return this.nxG.epy();
    }

    @Override
    public boolean remove(Object object0) {
    }

    @Override
    public boolean removeAll(Collection collection0) {
    }

    @Override
    public boolean retainAll(Collection collection0) {
    }
}

