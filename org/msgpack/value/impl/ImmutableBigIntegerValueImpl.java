package org.msgpack.value.impl;

import java.io.IOException;
import java.math.BigInteger;
import org.msgpack.core.MessageFormat;
import org.msgpack.core.MessageIntegerOverflowException;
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
import org.msgpack.value.IntegerValue;
import org.msgpack.value.NumberValue;
import org.msgpack.value.Value;
import org.msgpack.value.ValueType;

public class ImmutableBigIntegerValueImpl extends AbstractImmutableValue implements ImmutableIntegerValue {
    private static final BigInteger BYTE_MAX;
    private static final BigInteger BYTE_MIN;
    private static final BigInteger INT_MAX;
    private static final BigInteger INT_MIN;
    private static final BigInteger LONG_MAX;
    private static final BigInteger LONG_MIN;
    private static final BigInteger SHORT_MAX;
    private static final BigInteger SHORT_MIN;
    private final BigInteger value;

    static {
        ImmutableBigIntegerValueImpl.BYTE_MIN = BigInteger.valueOf(0xFFFFFFFFFFFFFF80L);
        ImmutableBigIntegerValueImpl.BYTE_MAX = BigInteger.valueOf(0x7FL);
        ImmutableBigIntegerValueImpl.SHORT_MIN = BigInteger.valueOf(0xFFFFFFFFFFFF8000L);
        ImmutableBigIntegerValueImpl.SHORT_MAX = BigInteger.valueOf(0x7FFFL);
        ImmutableBigIntegerValueImpl.INT_MIN = BigInteger.valueOf(0xFFFFFFFF80000000L);
        ImmutableBigIntegerValueImpl.INT_MAX = BigInteger.valueOf(0x7FFFFFFFL);
        ImmutableBigIntegerValueImpl.LONG_MIN = BigInteger.valueOf(0x8000000000000000L);
        ImmutableBigIntegerValueImpl.LONG_MAX = BigInteger.valueOf(0x7FFFFFFFFFFFFFFFL);
    }

    public ImmutableBigIntegerValueImpl(BigInteger bigInteger0) {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.ImmutableValue
    public ImmutableArrayValue asArrayValue() {
    }

    @Override  // org.msgpack.value.IntegerValue
    public BigInteger asBigInteger() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.ImmutableValue
    public ImmutableBinaryValue asBinaryValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.ImmutableValue
    public ImmutableBooleanValue asBooleanValue() {
    }

    @Override  // org.msgpack.value.IntegerValue
    public byte asByte() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue
    public ImmutableExtensionValue asExtensionValue() {
        return super.asExtensionValue();
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.ImmutableValue
    public ImmutableFloatValue asFloatValue() {
    }

    @Override  // org.msgpack.value.IntegerValue
    public int asInt() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.ImmutableValue
    public ImmutableIntegerValue asIntegerValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public IntegerValue asIntegerValue() {
    }

    @Override  // org.msgpack.value.IntegerValue
    public long asLong() {
        if(this.isInLongRange()) {
            return this.value.longValue();
        }
        throw new MessageIntegerOverflowException(this.value);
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

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public NumberValue asNumberValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.ImmutableValue
    public ImmutableRawValue asRawValue() {
    }

    @Override  // org.msgpack.value.IntegerValue
    public short asShort() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.ImmutableValue
    public ImmutableStringValue asStringValue() {
        return super.asStringValue();
    }

    @Override  // org.msgpack.value.Value
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(!(object0 instanceof Value)) {
            return false;
        }
        if(!((Value)object0).isIntegerValue()) {
            return false;
        }
        BigInteger bigInteger0 = ((Value)object0).asIntegerValue().toBigInteger();
        return this.value.equals(bigInteger0);
    }

    @Override  // org.msgpack.value.Value
    public ValueType getValueType() {
    }

    @Override
    public int hashCode() {
        if(ImmutableBigIntegerValueImpl.INT_MIN.compareTo(this.value) <= 0 && this.value.compareTo(ImmutableBigIntegerValueImpl.INT_MAX) <= 0) {
            return (int)this.value.longValue();
        }
        if(ImmutableBigIntegerValueImpl.LONG_MIN.compareTo(this.value) <= 0 && this.value.compareTo(ImmutableBigIntegerValueImpl.LONG_MAX) <= 0) {
            long v = this.value.longValue();
            return (int)(v ^ v >>> 0x20);
        }
        return this.value.hashCode();
    }

    public ImmutableIntegerValue immutableValue() {
    }

    @Override  // org.msgpack.value.Value
    public ImmutableValue immutableValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public boolean isArrayValue() {
        return super.isArrayValue();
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

    @Override  // org.msgpack.value.IntegerValue
    public boolean isInByteRange() {
    }

    @Override  // org.msgpack.value.IntegerValue
    public boolean isInIntRange() {
    }

    @Override  // org.msgpack.value.IntegerValue
    public boolean isInLongRange() {
    }

    @Override  // org.msgpack.value.IntegerValue
    public boolean isInShortRange() {
        return this.value.compareTo(ImmutableBigIntegerValueImpl.SHORT_MIN) >= 0 && this.value.compareTo(ImmutableBigIntegerValueImpl.SHORT_MAX) <= 0;
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public boolean isIntegerValue() {
        return super.isIntegerValue();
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

    public static MessageFormat mostSuccinctMessageFormat(IntegerValue integerValue0) {
        if(integerValue0.isInByteRange()) {
            return MessageFormat.INT8;
        }
        if(integerValue0.isInShortRange()) {
            return MessageFormat.INT16;
        }
        if(integerValue0.isInIntRange()) {
            return MessageFormat.INT32;
        }
        return integerValue0.isInLongRange() ? MessageFormat.INT64 : MessageFormat.UINT64;
    }

    @Override  // org.msgpack.value.IntegerValue
    public MessageFormat mostSuccinctMessageFormat() {
        return ImmutableBigIntegerValueImpl.mostSuccinctMessageFormat(this);
    }

    @Override  // org.msgpack.value.NumberValue
    public BigInteger toBigInteger() {
    }

    @Override  // org.msgpack.value.NumberValue
    public byte toByte() {
    }

    @Override  // org.msgpack.value.NumberValue
    public double toDouble() {
    }

    @Override  // org.msgpack.value.NumberValue
    public float toFloat() {
    }

    @Override  // org.msgpack.value.NumberValue
    public int toInt() {
        return this.value.intValue();
    }

    @Override  // org.msgpack.value.Value
    public String toJson() {
    }

    @Override  // org.msgpack.value.NumberValue
    public long toLong() {
        return this.value.longValue();
    }

    @Override  // org.msgpack.value.NumberValue
    public short toShort() {
    }

    @Override
    public String toString() {
    }

    @Override  // org.msgpack.value.Value
    public void writeTo(MessagePacker messagePacker0) throws IOException {
    }
}

