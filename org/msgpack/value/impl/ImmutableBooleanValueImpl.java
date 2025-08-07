package org.msgpack.value.impl;

import java.io.IOException;
import org.msgpack.core.MessagePacker;
import org.msgpack.value.BooleanValue;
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
import org.msgpack.value.ValueType;

public class ImmutableBooleanValueImpl extends AbstractImmutableValue implements ImmutableBooleanValue {
    public static final ImmutableBooleanValue FALSE;
    public static final ImmutableBooleanValue TRUE;
    private final boolean value;

    static {
    }

    private ImmutableBooleanValueImpl(boolean z) {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.ImmutableValue
    public ImmutableArrayValue asArrayValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.ImmutableValue
    public ImmutableBinaryValue asBinaryValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public BooleanValue asBooleanValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.ImmutableValue
    public ImmutableBooleanValue asBooleanValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue
    public ImmutableExtensionValue asExtensionValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.ImmutableValue
    public ImmutableFloatValue asFloatValue() {
        return super.asFloatValue();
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
        return super.asNumberValue();
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.ImmutableValue
    public ImmutableRawValue asRawValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.ImmutableValue
    public ImmutableStringValue asStringValue() {
    }

    @Override  // org.msgpack.value.Value
    public boolean equals(Object object0) {
    }

    @Override  // org.msgpack.value.BooleanValue
    public boolean getBoolean() {
    }

    @Override  // org.msgpack.value.Value
    public ValueType getValueType() {
    }

    @Override
    public int hashCode() {
    }

    public ImmutableBooleanValue immutableValue() {
    }

    @Override  // org.msgpack.value.Value
    public ImmutableValue immutableValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public boolean isArrayValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public boolean isBinaryValue() {
        return super.isBinaryValue();
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public boolean isBooleanValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public boolean isExtensionValue() {
        return super.isExtensionValue();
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

    @Override  // org.msgpack.value.Value
    public String toJson() {
    }

    @Override
    public String toString() {
        return this.toJson();
    }

    @Override  // org.msgpack.value.Value
    public void writeTo(MessagePacker messagePacker0) throws IOException {
    }
}

