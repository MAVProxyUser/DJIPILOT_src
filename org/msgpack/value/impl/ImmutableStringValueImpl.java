package org.msgpack.value.impl;

import java.io.IOException;
import org.msgpack.core.MessagePacker;
import org.msgpack.value.ImmutableStringValue;
import org.msgpack.value.ImmutableValue;
import org.msgpack.value.StringValue;
import org.msgpack.value.ValueType;

public class ImmutableStringValueImpl extends AbstractImmutableRawValue implements ImmutableStringValue {
    public ImmutableStringValueImpl(String s) {
        super(s);
    }

    public ImmutableStringValueImpl(byte[] arr_b) {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableRawValue, org.msgpack.value.ImmutableValue
    public ImmutableStringValue asStringValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public StringValue asStringValue() {
        return this.asStringValue();
    }

    @Override  // org.msgpack.value.Value
    public boolean equals(Object object0) {
    }

    @Override  // org.msgpack.value.Value
    public ValueType getValueType() {
    }

    @Override
    public int hashCode() {
    }

    public ImmutableStringValue immutableValue() {
    }

    @Override  // org.msgpack.value.Value
    public ImmutableValue immutableValue() {
    }

    @Override  // org.msgpack.value.Value
    public void writeTo(MessagePacker messagePacker0) throws IOException {
    }
}

