package org.msgpack.value.impl;

import org.msgpack.core.MessageTypeCastException;
import org.msgpack.value.ArrayValue;
import org.msgpack.value.BinaryValue;
import org.msgpack.value.BooleanValue;
import org.msgpack.value.ExtensionValue;
import org.msgpack.value.FloatValue;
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
import org.msgpack.value.IntegerValue;
import org.msgpack.value.MapValue;
import org.msgpack.value.NilValue;
import org.msgpack.value.NumberValue;
import org.msgpack.value.RawValue;
import org.msgpack.value.StringValue;

abstract class AbstractImmutableValue implements ImmutableValue {
    @Override  // org.msgpack.value.Value
    public ArrayValue asArrayValue() {
    }

    @Override  // org.msgpack.value.ImmutableValue
    public ImmutableArrayValue asArrayValue() {
    }

    @Override  // org.msgpack.value.Value
    public BinaryValue asBinaryValue() {
    }

    @Override  // org.msgpack.value.ImmutableValue
    public ImmutableBinaryValue asBinaryValue() {
    }

    @Override  // org.msgpack.value.Value
    public BooleanValue asBooleanValue() {
    }

    @Override  // org.msgpack.value.ImmutableValue
    public ImmutableBooleanValue asBooleanValue() {
    }

    @Override  // org.msgpack.value.Value
    public ExtensionValue asExtensionValue() {
    }

    public ImmutableExtensionValue asExtensionValue() {
    }

    @Override  // org.msgpack.value.Value
    public FloatValue asFloatValue() {
    }

    @Override  // org.msgpack.value.ImmutableValue
    public ImmutableFloatValue asFloatValue() {
        throw new MessageTypeCastException();
    }

    @Override  // org.msgpack.value.ImmutableValue
    public ImmutableIntegerValue asIntegerValue() {
    }

    @Override  // org.msgpack.value.Value
    public IntegerValue asIntegerValue() {
    }

    @Override  // org.msgpack.value.ImmutableValue
    public ImmutableMapValue asMapValue() {
    }

    @Override  // org.msgpack.value.Value
    public MapValue asMapValue() {
        return this.asMapValue();
    }

    @Override  // org.msgpack.value.ImmutableValue
    public ImmutableNilValue asNilValue() {
    }

    @Override  // org.msgpack.value.Value
    public NilValue asNilValue() {
    }

    public ImmutableNumberValue asNumberValue() {
        throw new MessageTypeCastException();
    }

    @Override  // org.msgpack.value.Value
    public NumberValue asNumberValue() {
        return this.asNumberValue();
    }

    @Override  // org.msgpack.value.ImmutableValue
    public ImmutableRawValue asRawValue() {
    }

    @Override  // org.msgpack.value.Value
    public RawValue asRawValue() {
    }

    @Override  // org.msgpack.value.ImmutableValue
    public ImmutableStringValue asStringValue() {
        throw new MessageTypeCastException();
    }

    @Override  // org.msgpack.value.Value
    public StringValue asStringValue() {
    }

    @Override  // org.msgpack.value.Value
    public boolean isArrayValue() {
    }

    @Override  // org.msgpack.value.Value
    public boolean isBinaryValue() {
    }

    @Override  // org.msgpack.value.Value
    public boolean isBooleanValue() {
    }

    @Override  // org.msgpack.value.Value
    public boolean isExtensionValue() {
    }

    @Override  // org.msgpack.value.Value
    public boolean isFloatValue() {
    }

    @Override  // org.msgpack.value.Value
    public boolean isIntegerValue() {
    }

    @Override  // org.msgpack.value.Value
    public boolean isMapValue() {
    }

    @Override  // org.msgpack.value.Value
    public boolean isNilValue() {
    }

    @Override  // org.msgpack.value.Value
    public boolean isNumberValue() {
    }

    @Override  // org.msgpack.value.Value
    public boolean isRawValue() {
    }

    @Override  // org.msgpack.value.Value
    public boolean isStringValue() {
        return this.getValueType().isStringType();
    }
}

