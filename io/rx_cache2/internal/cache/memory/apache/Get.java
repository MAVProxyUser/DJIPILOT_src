package io.rx_cache2.internal.cache.memory.apache;

import java.util.Collection;
import java.util.Set;

public interface Get {
    boolean containsKey(Object arg1);

    boolean containsValue(Object arg1);

    Set entrySet();

    Object get(Object arg1);

    boolean isEmpty();

    Set keySet();

    Object remove(Object arg1);

    int size();

    Collection values();
}

