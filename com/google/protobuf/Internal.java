package com.google.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

public final class Internal {
    public interface BooleanList extends ProtobufList {
        void addBoolean(boolean arg1);

        boolean getBoolean(int arg1);

        BooleanList mutableCopyWithCapacity(int arg1);

        boolean setBoolean(int arg1, boolean arg2);
    }

    public interface DoubleList extends ProtobufList {
        void addDouble(double arg1);

        double getDouble(int arg1);

        DoubleList mutableCopyWithCapacity(int arg1);

        double setDouble(int arg1, double arg2);
    }

    public interface EnumLite {
        int getNumber();
    }

    public interface EnumLiteMap {
        EnumLite findValueByNumber(int arg1);
    }

    public interface EnumVerifier {
        boolean isInRange(int arg1);
    }

    public interface FloatList extends ProtobufList {
        void addFloat(float arg1);

        float getFloat(int arg1);

        FloatList mutableCopyWithCapacity(int arg1);

        float setFloat(int arg1, float arg2);
    }

    public interface IntList extends ProtobufList {
        void addInt(int arg1);

        int getInt(int arg1);

        IntList mutableCopyWithCapacity(int arg1);

        int setInt(int arg1, int arg2);
    }

    public static class ListAdapter extends AbstractList {
        public interface Converter {
            Object convert(Object arg1);
        }

        private final Converter converter;
        private final List fromList;

        public ListAdapter(List list0, Converter internal$ListAdapter$Converter0) {
        }

        @Override
        public Object get(int v) {
            Object object0 = this.fromList.get(v);
            return this.converter.convert(object0);
        }

        @Override
        public int size() {
        }
    }

    public interface LongList extends ProtobufList {
        void addLong(long arg1);

        long getLong(int arg1);

        LongList mutableCopyWithCapacity(int arg1);

        long setLong(int arg1, long arg2);
    }

    public static class MapAdapter extends AbstractMap {
        public interface com.google.protobuf.Internal.MapAdapter.Converter {
            Object doBackward(Object arg1);

            Object doForward(Object arg1);
        }

        class EntryAdapter implements Map.Entry {
            private final Map.Entry realEntry;

            public EntryAdapter(MapAdapter internal$MapAdapter0, Map.Entry map$Entry0) {
            }

            @Override
            public boolean equals(Object object0) {
            }

            @Override
            public Object getKey() {
            }

            @Override
            public Object getValue() {
                return MapAdapter.access$000(MapAdapter.this).doForward(this.realEntry.getValue());
            }

            @Override
            public int hashCode() {
            }

            @Override
            public Object setValue(Object object0) {
            }
        }

        class IteratorAdapter implements Iterator {
            private final Iterator realIterator;

            public IteratorAdapter(Iterator iterator0) {
                this.realIterator = iterator0;
            }

            @Override
            public boolean hasNext() {
            }

            @Override
            public Object next() {
            }

            public Map.Entry next() {
                Object object0 = this.realIterator.next();
                return new EntryAdapter(MapAdapter.this, ((Map.Entry)object0));
            }

            @Override
            public void remove() {
                this.realIterator.remove();
            }
        }

        class SetAdapter extends AbstractSet {
            private final Set realSet;

            public SetAdapter(Set set0) {
                this.realSet = set0;
            }

            @Override
            public Iterator iterator() {
                Iterator iterator0 = this.realSet.iterator();
                return new IteratorAdapter(MapAdapter.this, iterator0);
            }

            @Override
            public int size() {
                return this.realSet.size();
            }
        }

        private final Map realMap;
        private final com.google.protobuf.Internal.MapAdapter.Converter valueConverter;

        public MapAdapter(Map map0, com.google.protobuf.Internal.MapAdapter.Converter internal$MapAdapter$Converter0) {
            this.realMap = map0;
            this.valueConverter = internal$MapAdapter$Converter0;
        }

        static com.google.protobuf.Internal.MapAdapter.Converter access$000(MapAdapter internal$MapAdapter0) {
        }

        @Override
        public Set entrySet() {
        }

        @Override
        public Object get(Object object0) {
            Object object1 = this.realMap.get(object0);
            return object1 == null ? null : this.valueConverter.doForward(object1);
        }

        public static com.google.protobuf.Internal.MapAdapter.Converter newEnumConverter(EnumLiteMap internal$EnumLiteMap0, EnumLite internal$EnumLite0) {

            final class com.google.protobuf.Internal.MapAdapter.1 implements com.google.protobuf.Internal.MapAdapter.Converter {
                final EnumLiteMap val$enumMap;
                final EnumLite val$unrecognizedValue;

                com.google.protobuf.Internal.MapAdapter.1(EnumLiteMap internal$EnumLiteMap0, EnumLite internal$EnumLite0) {
                }

                public Integer doBackward(EnumLite internal$EnumLite0) {
                }

                @Override  // com.google.protobuf.Internal$MapAdapter$Converter
                public Object doBackward(Object object0) {
                }

                public EnumLite doForward(Integer integer0) {
                }

                @Override  // com.google.protobuf.Internal$MapAdapter$Converter
                public Object doForward(Object object0) {
                }
            }

        }

        @Override
        public Object put(Object object0, Object object1) {
        }
    }

    public interface ProtobufList extends List, RandomAccess {
        boolean isModifiable();

        void makeImmutable();

        ProtobufList mutableCopyWithCapacity(int arg1);
    }

    private static final int DEFAULT_BUFFER_SIZE;
    public static final byte[] EMPTY_BYTE_ARRAY;
    public static final ByteBuffer EMPTY_BYTE_BUFFER;
    public static final CodedInputStream EMPTY_CODED_INPUT_STREAM;
    static final Charset ISO_8859_1;
    static final Charset UTF_8;

    static {
    }

    public static byte[] byteArrayDefaultValue(String s) {
    }

    public static ByteBuffer byteBufferDefaultValue(String s) {
    }

    public static ByteString bytesDefaultValue(String s) {
    }

    static Object checkNotNull(Object object0) {
    }

    static Object checkNotNull(Object object0, String s) {
        if(object0 != null) {
            return object0;
        }
        throw new NullPointerException(s);
    }

    public static ByteBuffer copyByteBuffer(ByteBuffer byteBuffer0) {
    }

    public static boolean equals(List list0, List list1) {
    }

    public static boolean equalsByteBuffer(ByteBuffer byteBuffer0, ByteBuffer byteBuffer1) {
    }

    public static boolean equalsByteBuffer(List list0, List list1) {
        if(list0.size() != list1.size()) {
            return false;
        }
        for(int v = 0; v < list0.size(); ++v) {
            if(!Internal.equalsByteBuffer(((ByteBuffer)list0.get(v)), ((ByteBuffer)list1.get(v)))) {
                return false;
            }
        }
        return true;
    }

    public static MessageLite getDefaultInstance(Class class0) {
    }

    public static int hashBoolean(boolean z) {
    }

    public static int hashCode(List list0) {
    }

    public static int hashCode(byte[] arr_b) {
    }

    static int hashCode(byte[] arr_b, int v, int v1) {
        int v2 = Internal.partialHash(v1, arr_b, v, v1);
        return v2 == 0 ? 1 : v2;
    }

    public static int hashCodeByteBuffer(ByteBuffer byteBuffer0) {
    }

    public static int hashCodeByteBuffer(List list0) {
        int v = 1;
        for(Object object0: list0) {
            v = v * 0x1F + Internal.hashCodeByteBuffer(((ByteBuffer)object0));
        }
        return v;
    }

    public static int hashEnum(EnumLite internal$EnumLite0) {
    }

    public static int hashEnumList(List list0) {
    }

    public static int hashLong(long v) {
    }

    public static boolean isValidUtf8(ByteString byteString0) {
    }

    public static boolean isValidUtf8(byte[] arr_b) {
        return Utf8.isValidUtf8(arr_b);
    }

    static Object mergeMessage(Object object0, Object object1) {
        return ((MessageLite)object0).toBuilder().mergeFrom(((MessageLite)object1)).buildPartial();
    }

    static int partialHash(int v, byte[] arr_b, int v1, int v2) {
    }

    public static String stringDefaultValue(String s) {
    }

    public static byte[] toByteArray(String s) {
    }

    public static String toStringUtf8(byte[] arr_b) {
    }
}

