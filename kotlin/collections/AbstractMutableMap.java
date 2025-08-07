package kotlin.collections;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.markers.KMutableMap;

public abstract class AbstractMutableMap extends AbstractMap implements Map, KMutableMap {
    public Collection bd() {
    }

    @Override
    public final Set entrySet() {
    }

    public abstract Set eoE();

    public Set getKeys() {
    }

    public int getSize() {
    }

    @Override
    public final Set keySet() {
    }

    @Override
    public abstract Object put(Object arg1, Object arg2);

    @Override
    public final int size() {
        return this.getSize();
    }

    @Override
    public final Collection values() {
    }
}

