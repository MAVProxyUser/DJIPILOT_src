package androidx.collection;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

public class ArrayMap extends SimpleArrayMap implements Map {
    MapCollections vC;

    public ArrayMap() {
    }

    public ArrayMap(int v) {
    }

    public ArrayMap(SimpleArrayMap simpleArrayMap0) {
    }

    private MapCollections aR() {

        class androidx.collection.ArrayMap.1 extends MapCollections {
            final ArrayMap vD;

            androidx.collection.ArrayMap.1(ArrayMap arrayMap0) {
            }

            @Override  // androidx.collection.MapCollections
            protected void Illlllllll(int v) {
            }

            @Override  // androidx.collection.MapCollections
            protected Object Wwwwwwwwwwwwwwwwww(int v, int v1) {
            }

            @Override  // androidx.collection.MapCollections
            protected int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0) {
            }

            @Override  // androidx.collection.MapCollections
            protected int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0) {
            }

            @Override  // androidx.collection.MapCollections
            protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1) {
                this.vD.put(object0, object1);
            }

            @Override  // androidx.collection.MapCollections
            protected Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Object object0) {
            }

            @Override  // androidx.collection.MapCollections
            protected int aS() {
                return this.vD.mSize;
            }

            @Override  // androidx.collection.MapCollections
            protected Map aT() {
            }

            @Override  // androidx.collection.MapCollections
            protected void aU() {
            }
        }

    }

    public boolean containsAll(Collection collection0) {
        return MapCollections.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, collection0);
    }

    @Override
    public Set entrySet() {
    }

    @Override
    public Set keySet() {
    }

    @Override
    public void putAll(Map map0) {
    }

    public boolean removeAll(Collection collection0) {
    }

    public boolean retainAll(Collection collection0) {
        return MapCollections.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, collection0);
    }

    @Override
    public Collection values() {
        return this.aR().bd();
    }
}

