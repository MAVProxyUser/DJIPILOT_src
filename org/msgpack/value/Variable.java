package org.msgpack.value;

import java.io.IOException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.msgpack.core.MessageFormat;
import org.msgpack.core.MessageIntegerOverflowException;
import org.msgpack.core.MessagePacker;
import org.msgpack.core.MessageTypeCastException;

public class Variable implements Value {
    abstract class AbstractNumberValueAccessor extends AbstractValueAccessor implements NumberValue {
        private AbstractNumberValueAccessor(Variable variable0) {
        }

        AbstractNumberValueAccessor(Variable variable0, org.msgpack.value.Variable.1 variable$10) {
        }

        @Override  // org.msgpack.value.Variable$AbstractValueAccessor, org.msgpack.value.Value
        public NumberValue asNumberValue() {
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
        }

        @Override  // org.msgpack.value.NumberValue
        public long toLong() {
        }

        @Override  // org.msgpack.value.NumberValue
        public short toShort() {
            return Variable.access$1100(Variable.this) == Type.BIG_INTEGER ? ((BigInteger)Variable.this.objectValue).shortValue() : ((short)(((int)Variable.access$1000(Variable.this))));
        }
    }

    abstract class AbstractRawValueAccessor extends AbstractValueAccessor implements RawValue {
        private AbstractRawValueAccessor(Variable variable0) {
        }

        AbstractRawValueAccessor(Variable variable0, org.msgpack.value.Variable.1 variable$10) {
        }

        @Override  // org.msgpack.value.RawValue
        public byte[] asByteArray() {
        }

        @Override  // org.msgpack.value.RawValue
        public ByteBuffer asByteBuffer() {
        }

        @Override  // org.msgpack.value.Variable$AbstractValueAccessor, org.msgpack.value.Value
        public RawValue asRawValue() {
        }

        @Override  // org.msgpack.value.RawValue
        public String asString() {
        }

        @Override  // org.msgpack.value.Variable$AbstractValueAccessor, org.msgpack.value.RawValue
        public String toString() {
        }
    }

    abstract class AbstractValueAccessor implements Value {
        private AbstractValueAccessor() {
        }

        AbstractValueAccessor(Variable variable0, org.msgpack.value.Variable.1 variable$10) {
        }

        @Override  // org.msgpack.value.Value
        public ArrayValue asArrayValue() {
        }

        @Override  // org.msgpack.value.Value
        public BinaryValue asBinaryValue() {
            throw new MessageTypeCastException();
        }

        @Override  // org.msgpack.value.Value
        public BooleanValue asBooleanValue() {
        }

        @Override  // org.msgpack.value.Value
        public ExtensionValue asExtensionValue() {
        }

        @Override  // org.msgpack.value.Value
        public FloatValue asFloatValue() {
        }

        @Override  // org.msgpack.value.Value
        public IntegerValue asIntegerValue() {
            throw new MessageTypeCastException();
        }

        @Override  // org.msgpack.value.Value
        public MapValue asMapValue() {
        }

        @Override  // org.msgpack.value.Value
        public NilValue asNilValue() {
        }

        @Override  // org.msgpack.value.Value
        public NumberValue asNumberValue() {
        }

        @Override  // org.msgpack.value.Value
        public RawValue asRawValue() {
        }

        @Override  // org.msgpack.value.Value
        public StringValue asStringValue() {
        }

        @Override  // org.msgpack.value.Value
        public boolean equals(Object object0) {
            return Variable.this.equals(object0);
        }

        @Override
        public int hashCode() {
            return Variable.this.hashCode();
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
        }

        @Override  // org.msgpack.value.Value
        public String toJson() {
        }

        @Override
        public String toString() {
            return Variable.this.toString();
        }
    }

    class ArrayValueAccessor extends AbstractValueAccessor implements ArrayValue {
        private ArrayValueAccessor(Variable variable0) {
        }

        ArrayValueAccessor(Variable variable0, org.msgpack.value.Variable.1 variable$10) {
        }

        @Override  // org.msgpack.value.Variable$AbstractValueAccessor, org.msgpack.value.Value
        public ArrayValue asArrayValue() {
            return this;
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

        public ImmutableArrayValue immutableValue() {
        }

        @Override  // org.msgpack.value.Value
        public ImmutableValue immutableValue() {
        }

        @Override  // org.msgpack.value.ArrayValue
        public Iterator iterator() {
            return this.list().iterator();
        }

        @Override  // org.msgpack.value.ArrayValue
        public List list() {
        }

        @Override  // org.msgpack.value.ArrayValue
        public int size() {
            return this.list().size();
        }

        @Override  // org.msgpack.value.Value
        public void writeTo(MessagePacker messagePacker0) throws IOException {
        }
    }

    class BinaryValueAccessor extends AbstractRawValueAccessor implements BinaryValue {
        private BinaryValueAccessor(Variable variable0) {
        }

        BinaryValueAccessor(Variable variable0, org.msgpack.value.Variable.1 variable$10) {
        }

        @Override  // org.msgpack.value.Variable$AbstractValueAccessor, org.msgpack.value.Value
        public BinaryValue asBinaryValue() {
            return this;
        }

        @Override  // org.msgpack.value.Value
        public ValueType getValueType() {
        }

        public ImmutableBinaryValue immutableValue() {
            return ValueFactory.newBinary(this.asByteArray());
        }

        @Override  // org.msgpack.value.Value
        public ImmutableValue immutableValue() {
        }

        @Override  // org.msgpack.value.Value
        public void writeTo(MessagePacker messagePacker0) throws IOException {
            byte[] arr_b = (byte[])Variable.access$1200(Variable.this);
            messagePacker0.packBinaryHeader(arr_b.length);
            messagePacker0.writePayload(arr_b);
        }
    }

    class BooleanValueAccessor extends AbstractValueAccessor implements BooleanValue {
        private BooleanValueAccessor() {
            super(variable0, null);
        }

        BooleanValueAccessor(Variable variable0, org.msgpack.value.Variable.1 variable$10) {
        }

        @Override  // org.msgpack.value.Variable$AbstractValueAccessor, org.msgpack.value.Value
        public BooleanValue asBooleanValue() {
            return this;
        }

        @Override  // org.msgpack.value.BooleanValue
        public boolean getBoolean() {
        }

        @Override  // org.msgpack.value.Value
        public ValueType getValueType() {
        }

        public ImmutableBooleanValue immutableValue() {
        }

        @Override  // org.msgpack.value.Value
        public ImmutableValue immutableValue() {
        }

        @Override  // org.msgpack.value.Value
        public void writeTo(MessagePacker messagePacker0) throws IOException {
        }
    }

    class ExtensionValueAccessor extends AbstractValueAccessor implements ExtensionValue {
        private ExtensionValueAccessor(Variable variable0) {
        }

        ExtensionValueAccessor(Variable variable0, org.msgpack.value.Variable.1 variable$10) {
        }

        @Override  // org.msgpack.value.Variable$AbstractValueAccessor, org.msgpack.value.Value
        public ExtensionValue asExtensionValue() {
        }

        @Override  // org.msgpack.value.ExtensionValue
        public byte[] getData() {
        }

        @Override  // org.msgpack.value.ExtensionValue
        public byte getType() {
        }

        @Override  // org.msgpack.value.Value
        public ValueType getValueType() {
            return ValueType.EXTENSION;
        }

        public ImmutableExtensionValue immutableValue() {
        }

        @Override  // org.msgpack.value.Value
        public ImmutableValue immutableValue() {
        }

        @Override  // org.msgpack.value.Value
        public void writeTo(MessagePacker messagePacker0) throws IOException {
        }
    }

    class FloatValueAccessor extends AbstractNumberValueAccessor implements FloatValue {
        private FloatValueAccessor(Variable variable0) {
        }

        FloatValueAccessor(Variable variable0, org.msgpack.value.Variable.1 variable$10) {
        }

        @Override  // org.msgpack.value.Variable$AbstractValueAccessor, org.msgpack.value.Value
        public FloatValue asFloatValue() {
        }

        @Override  // org.msgpack.value.Value
        public ValueType getValueType() {
        }

        public ImmutableFloatValue immutableValue() {
        }

        @Override  // org.msgpack.value.Value
        public ImmutableValue immutableValue() {
            return this.immutableValue();
        }

        @Override  // org.msgpack.value.Value
        public void writeTo(MessagePacker messagePacker0) throws IOException {
        }
    }

    class IntegerValueAccessor extends AbstractNumberValueAccessor implements IntegerValue {
        private IntegerValueAccessor(Variable variable0) {
        }

        IntegerValueAccessor(Variable variable0, org.msgpack.value.Variable.1 variable$10) {
        }

        @Override  // org.msgpack.value.IntegerValue
        public BigInteger asBigInteger() {
        }

        @Override  // org.msgpack.value.IntegerValue
        public byte asByte() {
        }

        @Override  // org.msgpack.value.IntegerValue
        public int asInt() {
            if(this.isInIntRange()) {
                return (int)Variable.access$1000(Variable.this);
            }
            throw new MessageIntegerOverflowException(Variable.access$1000(Variable.this));
        }

        @Override  // org.msgpack.value.Variable$AbstractValueAccessor, org.msgpack.value.Value
        public IntegerValue asIntegerValue() {
        }

        @Override  // org.msgpack.value.IntegerValue
        public long asLong() {
        }

        @Override  // org.msgpack.value.IntegerValue
        public short asShort() {
            if(this.isInByteRange()) {
                return (short)(((int)Variable.access$1000(Variable.this)));
            }
            throw new MessageIntegerOverflowException(Variable.access$1000(Variable.this));
        }

        @Override  // org.msgpack.value.Value
        public ValueType getValueType() {
        }

        public ImmutableIntegerValue immutableValue() {
        }

        @Override  // org.msgpack.value.Value
        public ImmutableValue immutableValue() {
            return this.immutableValue();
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
        }

        @Override  // org.msgpack.value.IntegerValue
        public MessageFormat mostSuccinctMessageFormat() {
        }

        @Override  // org.msgpack.value.Value
        public void writeTo(MessagePacker messagePacker0) throws IOException {
        }
    }

    class MapValueAccessor extends AbstractValueAccessor implements MapValue {
        private MapValueAccessor(Variable variable0) {
        }

        MapValueAccessor(org.msgpack.value.Variable.1 variable$10) {
        }

        @Override  // org.msgpack.value.Variable$AbstractValueAccessor, org.msgpack.value.Value
        public MapValue asMapValue() {
            return this;
        }

        @Override  // org.msgpack.value.MapValue
        public Set entrySet() {
        }

        @Override  // org.msgpack.value.MapValue
        public Value[] getKeyValueArray() {
        }

        @Override  // org.msgpack.value.Value
        public ValueType getValueType() {
            return ValueType.MAP;
        }

        public ImmutableMapValue immutableValue() {
        }

        @Override  // org.msgpack.value.Value
        public ImmutableValue immutableValue() {
        }

        @Override  // org.msgpack.value.MapValue
        public Set keySet() {
            return this.map().keySet();
        }

        @Override  // org.msgpack.value.MapValue
        public Map map() {
        }

        @Override  // org.msgpack.value.MapValue
        public int size() {
        }

        @Override  // org.msgpack.value.MapValue
        public Collection values() {
            return this.map().values();
        }

        @Override  // org.msgpack.value.Value
        public void writeTo(MessagePacker messagePacker0) throws IOException {
        }
    }

    class NilValueAccessor extends AbstractValueAccessor implements NilValue {
        private NilValueAccessor(Variable variable0) {
        }

        NilValueAccessor(org.msgpack.value.Variable.1 variable$10) {
        }

        @Override  // org.msgpack.value.Variable$AbstractValueAccessor, org.msgpack.value.Value
        public NilValue asNilValue() {
        }

        @Override  // org.msgpack.value.Value
        public ValueType getValueType() {
        }

        public ImmutableNilValue immutableValue() {
        }

        @Override  // org.msgpack.value.Value
        public ImmutableValue immutableValue() {
            return this.immutableValue();
        }

        @Override  // org.msgpack.value.Value
        public void writeTo(MessagePacker messagePacker0) throws IOException {
            messagePacker0.packNil();
        }
    }

    class StringValueAccessor extends AbstractRawValueAccessor implements StringValue {
        private StringValueAccessor(Variable variable0) {
        }

        StringValueAccessor(Variable variable0, org.msgpack.value.Variable.1 variable$10) {
        }

        @Override  // org.msgpack.value.Variable$AbstractValueAccessor, org.msgpack.value.Value
        public StringValue asStringValue() {
            return this;
        }

        @Override  // org.msgpack.value.Value
        public ValueType getValueType() {
        }

        public ImmutableStringValue immutableValue() {
        }

        @Override  // org.msgpack.value.Value
        public ImmutableValue immutableValue() {
            return this.immutableValue();
        }

        @Override  // org.msgpack.value.Value
        public void writeTo(MessagePacker messagePacker0) throws IOException {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Type extends Enum {
        private static final Type[] $VALUES;
        public static final enum Type BIG_INTEGER;
        public static final enum Type BOOLEAN;
        public static final enum Type BYTE_ARRAY;
        public static final enum Type DOUBLE;
        public static final enum Type EXTENSION;
        public static final enum Type LIST;
        public static final enum Type LONG;
        public static final enum Type MAP;
        public static final enum Type NULL;
        public static final enum Type RAW_STRING;
        private final ValueType valueType;

        static {
        }

        private Type(String s, int v, ValueType valueType0) {
        }

        public ValueType getValueType() {
        }

        public static Type valueOf(String s) {
        }

        public static Type[] values() {
        }
    }

    private static final long BYTE_MAX;
    private static final long BYTE_MIN;
    private static final long INT_MAX;
    private static final long INT_MIN;
    private static final BigInteger LONG_MAX;
    private static final BigInteger LONG_MIN;
    private static final long SHORT_MAX;
    private static final long SHORT_MIN;
    private AbstractValueAccessor accessor;
    private final ArrayValueAccessor arrayAccessor;
    private final BinaryValueAccessor binaryAccessor;
    private final BooleanValueAccessor booleanAccessor;
    private double doubleValue;
    private final ExtensionValueAccessor extensionAccessor;
    private final FloatValueAccessor floatAccessor;
    private final IntegerValueAccessor integerAccessor;
    private long longValue;
    private final MapValueAccessor mapAccessor;
    private final NilValueAccessor nilAccessor;
    private Object objectValue;
    private final StringValueAccessor stringAccessor;
    private Type type;

    static {
        Variable.LONG_MIN = BigInteger.valueOf(0x8000000000000000L);
        Variable.LONG_MAX = BigInteger.valueOf(0x7FFFFFFFFFFFFFFFL);
    }

    public Variable() {
        this.nilAccessor = new NilValueAccessor(this, null);
        this.booleanAccessor = new BooleanValueAccessor(this, null);
        this.integerAccessor = new IntegerValueAccessor(this, null);
        this.floatAccessor = new FloatValueAccessor(this, null);
        this.binaryAccessor = new BinaryValueAccessor(this, null);
        this.stringAccessor = new StringValueAccessor(this, null);
        this.arrayAccessor = new ArrayValueAccessor(this, null);
        this.mapAccessor = new MapValueAccessor(this, null);
        this.extensionAccessor = new ExtensionValueAccessor(this, null);
        this.setNilValue();
    }

    static long access$1000(Variable variable0) {
    }

    static Type access$1100(Variable variable0) {
        return variable0.type;
    }

    static double access$1300(Variable variable0) {
    }

    @Override  // org.msgpack.value.Value
    public ArrayValue asArrayValue() {
    }

    @Override  // org.msgpack.value.Value
    public BinaryValue asBinaryValue() {
    }

    @Override  // org.msgpack.value.Value
    public BooleanValue asBooleanValue() {
    }

    @Override  // org.msgpack.value.Value
    public ExtensionValue asExtensionValue() {
    }

    @Override  // org.msgpack.value.Value
    public FloatValue asFloatValue() {
    }

    @Override  // org.msgpack.value.Value
    public IntegerValue asIntegerValue() {
    }

    @Override  // org.msgpack.value.Value
    public MapValue asMapValue() {
    }

    @Override  // org.msgpack.value.Value
    public NilValue asNilValue() {
    }

    @Override  // org.msgpack.value.Value
    public NumberValue asNumberValue() {
        if(this.isNumberValue()) {
            return (NumberValue)this.accessor;
        }
        throw new MessageTypeCastException();
    }

    @Override  // org.msgpack.value.Value
    public RawValue asRawValue() {
        if(this.isRawValue()) {
            return (RawValue)this.accessor;
        }
        throw new MessageTypeCastException();
    }

    @Override  // org.msgpack.value.Value
    public StringValue asStringValue() {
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

    @Override  // org.msgpack.value.Value
    public ImmutableValue immutableValue() {
    }

    @Override  // org.msgpack.value.Value
    public boolean isArrayValue() {
        return this.getValueType().isArrayType();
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
        return this.getValueType().isMapType();
    }

    @Override  // org.msgpack.value.Value
    public boolean isNilValue() {
    }

    @Override  // org.msgpack.value.Value
    public boolean isNumberValue() {
        return this.getValueType().isNumberType();
    }

    @Override  // org.msgpack.value.Value
    public boolean isRawValue() {
    }

    @Override  // org.msgpack.value.Value
    public boolean isStringValue() {
    }

    public Variable setArrayValue(List list0) {
        this.type = Type.LIST;
        this.accessor = this.arrayAccessor;
        this.objectValue = list0;
        return this;
    }

    public Variable setBinaryValue(byte[] arr_b) {
    }

    public Variable setBooleanValue(boolean z) {
    }

    public Variable setExtensionValue(byte b, byte[] arr_b) {
    }

    public Variable setFloatValue(double f) {
        this.type = Type.DOUBLE;
        this.accessor = this.floatAccessor;
        this.doubleValue = f;
        this.longValue = (long)f;
        return this;
    }

    public Variable setFloatValue(float f) {
    }

    public Variable setIntegerValue(long v) {
    }

    public Variable setIntegerValue(BigInteger bigInteger0) {
        if(bigInteger0.compareTo(Variable.LONG_MIN) >= 0 && bigInteger0.compareTo(Variable.LONG_MAX) <= 0) {
            this.type = Type.LONG;
            this.accessor = this.integerAccessor;
            this.longValue = bigInteger0.longValue();
            return this;
        }
        this.type = Type.BIG_INTEGER;
        this.accessor = this.integerAccessor;
        this.objectValue = bigInteger0;
        return this;
    }

    public Variable setMapValue(Map map0) {
    }

    public Variable setNilValue() {
    }

    public Variable setStringValue(String s) {
    }

    public Variable setStringValue(byte[] arr_b) {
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

    class org.msgpack.value.Variable.1 {
    }

}

