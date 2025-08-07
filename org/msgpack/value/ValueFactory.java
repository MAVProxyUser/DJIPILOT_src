package org.msgpack.value;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import org.msgpack.value.impl.ImmutableExtensionValueImpl;
import org.msgpack.value.impl.ImmutableMapValueImpl;
import org.msgpack.value.impl.ImmutableNilValueImpl;
import org.msgpack.value.impl.ImmutableStringValueImpl;

public final class ValueFactory {
    public static class MapBuilder {
        private final Map map;

        public MapValue build() {
            return ValueFactory.newMap(this.map);
        }

        public MapBuilder put(Map.Entry map$Entry0) {
            this.put(((Value)map$Entry0.getKey()), ((Value)map$Entry0.getValue()));
            return this;
        }

        public MapBuilder put(Value value0, Value value1) {
            this.map.put(value0, value1);
            return this;
        }

        public MapBuilder putAll(Iterable iterable0) {
        }

        public MapBuilder putAll(Map map0) {
            for(Object object0: map0.entrySet()) {
                this.put(((Map.Entry)object0));
            }
            return this;
        }
    }

    public static ImmutableArrayValue emptyArray() {
    }

    public static ImmutableMapValue emptyMap() {
    }

    public static ImmutableArrayValue newArray(List list0) {
    }

    public static ImmutableArrayValue newArray(Value[] arr_value) {
    }

    public static ImmutableArrayValue newArray(Value[] arr_value, boolean z) {
    }

    public static ImmutableBinaryValue newBinary(byte[] arr_b) {
    }

    public static ImmutableBinaryValue newBinary(byte[] arr_b, int v, int v1) {
    }

    public static ImmutableBinaryValue newBinary(byte[] arr_b, int v, int v1, boolean z) {
    }

    public static ImmutableBinaryValue newBinary(byte[] arr_b, boolean z) {
    }

    public static ImmutableBooleanValue newBoolean(boolean z) {
    }

    public static ImmutableExtensionValue newExtension(byte b, byte[] arr_b) {
        return new ImmutableExtensionValueImpl(b, arr_b);
    }

    public static ImmutableFloatValue newFloat(double f) {
    }

    public static ImmutableFloatValue newFloat(float f) {
    }

    public static ImmutableIntegerValue newInteger(byte b) {
    }

    public static ImmutableIntegerValue newInteger(int v) {
    }

    public static ImmutableIntegerValue newInteger(long v) {
    }

    public static ImmutableIntegerValue newInteger(BigInteger bigInteger0) {
    }

    public static ImmutableIntegerValue newInteger(short v) {
    }

    public static ImmutableMapValue newMap(Map map0) {
    }

    public static ImmutableMapValue newMap(Value[] arr_value) {
    }

    public static ImmutableMapValue newMap(Value[] arr_value, boolean z) {
        if(arr_value.length == 0) {
            return ImmutableMapValueImpl.empty();
        }
        return z ? new ImmutableMapValueImpl(arr_value) : new ImmutableMapValueImpl(((Value[])Arrays.copyOf(arr_value, arr_value.length)));
    }

    public static MapValue newMap(Map.Entry[] arr_map$Entry) {
    }

    public static MapBuilder newMapBuilder() {
    }

    public static Map.Entry newMapEntry(Value value0, Value value1) {
    }

    public static ImmutableNilValue newNil() {
        return ImmutableNilValueImpl.get();
    }

    public static ImmutableStringValue newString(String s) {
        return new ImmutableStringValueImpl(s);
    }

    public static ImmutableStringValue newString(byte[] arr_b) {
    }

    public static ImmutableStringValue newString(byte[] arr_b, int v, int v1) {
    }

    public static ImmutableStringValue newString(byte[] arr_b, int v, int v1, boolean z) {
        return !z || v != 0 || v1 != arr_b.length ? new ImmutableStringValueImpl(Arrays.copyOfRange(arr_b, v, v1)) : new ImmutableStringValueImpl(arr_b);
    }

    public static ImmutableStringValue newString(byte[] arr_b, boolean z) {
    }
}

