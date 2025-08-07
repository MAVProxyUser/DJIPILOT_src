package org.msgpack.value.impl;

import java.io.IOException;
import java.util.Arrays;
import org.msgpack.core.MessagePacker;
import org.msgpack.value.BinaryValue;
import org.msgpack.value.ImmutableBinaryValue;
import org.msgpack.value.ImmutableValue;
import org.msgpack.value.ValueType;

public class ImmutableBinaryValueImpl extends AbstractImmutableRawValue implements ImmutableBinaryValue {
    public ImmutableBinaryValueImpl(byte[] arr_b) {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public BinaryValue asBinaryValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableRawValue, org.msgpack.value.ImmutableValue
    public ImmutableBinaryValue asBinaryValue() {
    }

    @Override  // org.msgpack.value.Value
    public boolean equals(Object object0) {
    }

    @Override  // org.msgpack.value.Value
    public ValueType getValueType() {
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(this.data);
    }

    public ImmutableBinaryValue immutableValue() {
    }

    @Override  // org.msgpack.value.Value
    public ImmutableValue immutableValue() {
    }

    @Override  // org.msgpack.value.Value
    public void writeTo(MessagePacker messagePacker0) throws IOException {
    }
}

