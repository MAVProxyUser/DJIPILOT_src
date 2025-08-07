package org.msgpack.value.impl;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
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
import org.msgpack.value.RawValue;

public abstract class AbstractImmutableRawValue extends AbstractImmutableValue implements ImmutableRawValue {
    private static final char[] HEX_TABLE;
    private volatile CharacterCodingException codingException;
    protected final byte[] data;
    private volatile String decodedStringCache;

    static {
    }

    public AbstractImmutableRawValue(String s) {
    }

    public AbstractImmutableRawValue(byte[] arr_b) {
    }

    static void appendJsonString(StringBuilder stringBuilder0, String s) {
        stringBuilder0.append("\"");
        for(int v = 0; v < s.length(); ++v) {
            int v1 = s.charAt(v);
            if(v1 < 0x20) {
                switch(v1) {
                    case 8: {
                        stringBuilder0.append("\\b");
                        break;
                    }
                    case 9: {
                        stringBuilder0.append("\\t");
                        break;
                    }
                    case 10: {
                        stringBuilder0.append("\\n");
                        break;
                    }
                    case 12: {
                        stringBuilder0.append("\\f");
                        break;
                    }
                    case 13: {
                        stringBuilder0.append("\\r");
                        break;
                    }
                    default: {
                        AbstractImmutableRawValue.escapeChar(stringBuilder0, v1);
                    }
                }
            }
            else if(v1 <= 0x7F) {
                switch(v1) {
                    case 34: {
                        stringBuilder0.append("\\\"");
                        break;
                    }
                    case 92: {
                        stringBuilder0.append("\\\\");
                        break;
                    }
                    default: {
                        stringBuilder0.append(((char)v1));
                    }
                }
            }
            else if(v1 >= 0xD800 && v1 <= 0xDFFF) {
                AbstractImmutableRawValue.escapeChar(stringBuilder0, v1);
            }
            else {
                stringBuilder0.append(((char)v1));
            }
        }
        stringBuilder0.append("\"");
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

    @Override  // org.msgpack.value.RawValue
    public byte[] asByteArray() {
    }

    @Override  // org.msgpack.value.RawValue
    public ByteBuffer asByteBuffer() {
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
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public RawValue asRawValue() {
    }

    @Override  // org.msgpack.value.RawValue
    public String asString() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.ImmutableValue
    public ImmutableStringValue asStringValue() {
    }

    private void decodeString() {
    }

    private static void escapeChar(StringBuilder stringBuilder0, int v) {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public boolean isArrayValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public boolean isBinaryValue() {
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public boolean isBooleanValue() {
        return super.isBooleanValue();
    }

    @Override  // org.msgpack.value.impl.AbstractImmutableValue, org.msgpack.value.Value
    public boolean isExtensionValue() {
        return super.isExtensionValue();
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

    @Override  // org.msgpack.value.RawValue
    public String toString() {
    }
}

