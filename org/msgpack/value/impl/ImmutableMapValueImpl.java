package org.msgpack.value.impl;

import java.io.IOException;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import org.msgpack.core.MessagePacker;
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
import org.msgpack.value.MapValue;
import org.msgpack.value.Value;
import org.msgpack.value.ValueType;

public class ImmutableMapValueImpl extends AbstractImmutableValue implements ImmutableMapValue {
    static class EntryIterator implements Iterator {
        private int index;
        private Value[] kvs;

        public EntryIterator(Value[] arr_value, int v) {
        }

        @Override
        public boolean hasNext() {
        }

        @Override
        public Object next() {
        }

        public Value next() {
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    static class EntrySet extends AbstractSet {
        private final Value[] kvs;

        EntrySet(Value[] arr_value) {
        }

        @Override
        public Iterator iterator() {
        }

        @Override
        public int size() {
        }
    }

    static class EntrySetIterator implements Iterator {
        private int index;
        private final Value[] kvs;

        EntrySetIterator(Value[] arr_value) {
        }

        @Override
        public boolean hasNext() {
        }

        @Override
        public Object next() {
        }

        public Map.Entry next() {
        }

        @Override
        public void remove() {
        }
    }

    static class ImmutableMapValueMap extends AbstractMap {
        private final Value[] kvs;

        public ImmutableMapValueMap(Value[] arr_value) {
        }

        @Override
        public Set entrySet() {
        }
    }

    static class KeySet extends AbstractSet {
        private Value[] kvs;

        KeySet(Value[] arr_value) {
        }

        @Override
        public Iterator iterator() {
        }

        @Override
        public int size() {
        }
    }

    static class ValueCollection extends AbstractCollection {
        private Value[] kvs;

        ValueCollection(Value[] arr_value) {
        }

        @Override
        public Iterator iterator() {
        }

        @Override
        public int size() {
            return this.kvs.length / 2;
        }
    }

    private static final ImmutableMapValueImpl EMPTY;
    private final Value[] kvs;

    static {
    }

    public ImmutableMapValueImpl(Value[] arr_value) {
        this.kvs = arr_value;
    }

    private static void appendJsonKey(StringBuilder stringBuilder0, Value value0) {
    }

    private static void appendString(StringBuilder stringBuilder0, Value value0) {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.ImmutableValue
    public ImmutableArrayValue asArrayValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.ImmutableValue
    public ImmutableBinaryValue asBinaryValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.ImmutableValue
    public ImmutableBooleanValue asBooleanValue() {
        return super.asBooleanValue();
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue
    public ImmutableExtensionValue asExtensionValue() {
        return super.asExtensionValue();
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

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public MapValue asMapValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.ImmutableValue
    public ImmutableNilValue asNilValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue
    public ImmutableNumberValue asNumberValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.ImmutableValue
    public ImmutableRawValue asRawValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.ImmutableValue
    public ImmutableStringValue asStringValue() {
    }

    public static ImmutableMapValue empty() {
    }

    @Override  // org.msgpack.value.MapValue
    public Set entrySet() {
    }

    @Override  // org.msgpack.value.Value
    public boolean equals(Object object0) {
    }

    @Override  // org.msgpack.value.MapValue
    public Value[] getKeyValueArray() {
        return (Value[])Arrays.copyOf(this.kvs, this.kvs.length);
    }

    @Override  // org.msgpack.value.Value
    public ValueType getValueType() {
    }

    @Override
    public int hashCode() {
    }

    public ImmutableMapValue immutableValue() {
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
        return super.isFloatValue();
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public boolean isIntegerValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public boolean isMapValue() {
        return super.isMapValue();
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public boolean isNilValue() {
        return super.isNilValue();
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public boolean isNumberValue() {
        return super.isNumberValue();
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public boolean isRawValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public boolean isStringValue() {
    }

    @Override  // org.msgpack.value.MapValue
    public Set keySet() {
    }

    @Override  // org.msgpack.value.MapValue
    public Map map() {
    }

    @Override  // org.msgpack.value.MapValue
    public int size() {
    }

    @Override  // org.msgpack.value.Value
    public String toJson() {
        if(this.kvs.length == 0) {
            return "{}";
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("{");
        ImmutableMapValueImpl.appendJsonKey(stringBuilder0, this.kvs[0]);
        stringBuilder0.append(":");
        stringBuilder0.append(this.kvs[1].toJson());
        for(int v = 2; v < this.kvs.length; v += 2) {
            stringBuilder0.append(",");
            ImmutableMapValueImpl.appendJsonKey(stringBuilder0, this.kvs[v]);
            stringBuilder0.append(":");
            stringBuilder0.append(this.kvs[v + 1].toJson());
        }
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    @Override
    public String toString() {
    }

    @Override  // org.msgpack.value.MapValue
    public Collection values() {
    }

    @Override  // org.msgpack.value.Value
    public void writeTo(MessagePacker messagePacker0) throws IOException {
        messagePacker0.packMapHeader(this.kvs.length / 2);
        for(int v = 0; true; ++v) {
            Value[] arr_value = this.kvs;
            if(v >= arr_value.length) {
                return;
            }
            arr_value[v].writeTo(messagePacker0);
        }
    }
}

