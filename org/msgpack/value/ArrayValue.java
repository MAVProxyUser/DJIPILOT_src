package org.msgpack.value;

import java.util.Iterator;
import java.util.List;

public interface ArrayValue extends Iterable, Value {
    Value get(int arg1);

    Value getOrNilValue(int arg1);

    @Override
    Iterator iterator();

    List list();

    int size();
}

