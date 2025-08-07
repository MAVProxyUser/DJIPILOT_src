package org.msgpack.value.impl;

import java.io.IOException;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import org.msgpack.core.MessagePacker;
import org.msgpack.value.ArrayValue;
import org.msgpack.value.ImmutableArrayValue;
import org.msgpack.value.ImmutableBinaryValue;
import org.msgpack.value.ImmutableBooleanValue;
import org.msgpack.value.ImmutableExtensionValue;
import org.msgpack.value.ImmutableFloatValue;
import org.msgpack.value.ImmutableIntegerValue;
import org.msgpack.value.ImmutableMapValue;
import org.msgpack.value.ImmutableNilValue;
import org.msgpack.value.ImmutableNumberValue;
import org.msgpack.value.ImmutableRawValue;
import org.msgpack.value.ImmutableStringValue;
import org.msgpack.value.ImmutableValue;
import org.msgpack.value.Value;
import org.msgpack.value.ValueType;

public class ImmutableArrayValueImpl extends AbstractImmutableValue implements ImmutableArrayValue {
    static class ImmutableArrayValueList extends AbstractList {
        private final Value[] array;

        public ImmutableArrayValueList(Value[] arr_value) {
        }

        @Override
        public Object get(int v) {
        }

        public Value get(int v) {
        }

        @Override
        public int size() {
        }
    }

    static class Ite implements Iterator {
        private final Value[] array;
        private int index;

        public Ite(Value[] arr_value) {
        }

        @Override
        public boolean hasNext() {
        }

        @Override
        public Object next() {
        }

        public Value next() {
            int v = this.index;
            Value[] arr_value = this.array;
            if(v < arr_value.length) {
                this.index = v + 1;
                return arr_value[v];
            }
            throw new NoSuchElementException();
        }

        @Override
        public void remove() {
        }
    }

    private static final ImmutableArrayValueImpl EMPTY;
    private final Value[] array;

    static {
    }

    public ImmutableArrayValueImpl(Value[] arr_value) {
    }

    private static void appendString(StringBuilder stringBuilder0, Value value0) {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public ArrayValue asArrayValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.ImmutableValue
    public ImmutableArrayValue asArrayValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.ImmutableValue
    public ImmutableBinaryValue asBinaryValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.ImmutableValue
    public ImmutableBooleanValue asBooleanValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue
    public ImmutableExtensionValue asExtensionValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.ImmutableValue
    public ImmutableFloatValue asFloatValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.ImmutableValue
    public ImmutableIntegerValue asIntegerValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.ImmutableValue
    public ImmutableMapValue asMapValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.ImmutableValue
    public ImmutableNilValue asNilValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue
    public ImmutableNumberValue asNumberValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.ImmutableValue
    public ImmutableRawValue asRawValue() {
        return super.asRawValue();
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.ImmutableValue
    public ImmutableStringValue asStringValue() {
    }

    public static ImmutableArrayValue empty() {
    }

    @Override  // org.msgpack.value.Value
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(!(object0 instanceof Value)) {
            return false;
        }
        if((((Value)object0) instanceof ImmutableArrayValueImpl)) {
            return Arrays.equals(this.array, ((ImmutableArrayValueImpl)(((Value)object0))).array);
        }
        if(!((Value)object0).isArrayValue()) {
            return false;
        }
        ArrayValue arrayValue0 = ((Value)object0).asArrayValue();
        if(this.size() != arrayValue0.size()) {
            return false;
        }
        Iterator iterator0 = arrayValue0.iterator();
        int v = 0;
        while(v < this.array.length) {
            if(iterator0.hasNext()) {
                Value value0 = this.array[v];
                Object object1 = iterator0.next();
                if(!value0.equals(object1)) {
                    return false;
                }
                ++v;
                continue;
            }
            return false;
        }
        return true;
    }

    @Override  // org.msgpack.value.ArrayValue
    public Value get(int v) {
    }

    @Override  // org.msgpack.value.ArrayValue
    public Value getOrNilValue(int v) {
    }

    @Override  // org.msgpack.value.Value
    public ValueType getValueType() {
    }

    @Override
    public int hashCode() {
    }

    public ImmutableArrayValue immutableValue() {
        return this;
    }

    @Override  // org.msgpack.value.Value
    public ImmutableValue immutableValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public boolean isArrayValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public boolean isBinaryValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public boolean isBooleanValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public boolean isExtensionValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public boolean isFloatValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public boolean isIntegerValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public boolean isMapValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public boolean isNilValue() {
        return super.isNilValue();
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public boolean isNumberValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public boolean isRawValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public boolean isStringValue() {
    }

    @Override  // org.msgpack.value.ImmutableArrayValue
    public Iterator iterator() {
    }

    @Override  // org.msgpack.value.ImmutableArrayValue
    public List list() {
        return new ImmutableArrayValueList(this.array);
    }

    @Override  // org.msgpack.value.ArrayValue
    public int size() {
    }

    @Override  // org.msgpack.value.Value
    public String toJson() {
    }

    @Override
    public String toString() {
    }

    @Override  // org.msgpack.value.Value
    public void writeTo(MessagePacker messagePacker0) throws IOException {
    }
}

