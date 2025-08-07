package io.rx_cache2.internal.cache.memory.apache;

import java.util.Map;

public interface Put {
    void clear();

    Object put(Object arg1, Object arg2);

    void putAll(Map arg1);
}

