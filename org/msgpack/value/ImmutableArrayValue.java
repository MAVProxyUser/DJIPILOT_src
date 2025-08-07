package org.msgpack.value;

import java.util.Iterator;
import java.util.List;

public interface ImmutableArrayValue extends ArrayValue, ImmutableValue {
    @Override  // org.msgpack.value.ArrayValue
    Iterator iterator();

    @Override  // org.msgpack.value.ArrayValue
    List list();
}

