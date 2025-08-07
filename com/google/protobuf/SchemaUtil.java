package com.google.protobuf;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

final class SchemaUtil {
    private static final int DEFAULT_LOOK_UP_START_NUMBER;
    private static final Class GENERATED_MESSAGE_CLASS;
    private static final UnknownFieldSchema PROTO2_UNKNOWN_FIELD_SET_SCHEMA;
    private static final UnknownFieldSchema PROTO3_UNKNOWN_FIELD_SET_SCHEMA;
    private static final UnknownFieldSchema UNKNOWN_FIELD_SET_LITE_SCHEMA;

    static {
    }

    static int computeSizeBoolList(int v, List list0, boolean z) {
    }

    static int computeSizeBoolListNoTag(List list0) {
    }

    static int computeSizeByteStringList(int v, List list0) {
    }

    static int computeSizeEnumList(int v, List list0, boolean z) {
    }

    static int computeSizeEnumListNoTag(List list0) {
    }

    static int computeSizeFixed32List(int v, List list0, boolean z) {
        int v1 = list0.size();
        if(v1 == 0) {
            return 0;
        }
        return z ? CodedOutputStream.computeTagSize(v) + CodedOutputStream.computeLengthDelimitedFieldSize(v1 * 4) : v1 * CodedOutputStream.computeFixed32Size(v, 0);
    }

    static int computeSizeFixed32ListNoTag(List list0) {
    }

    static int computeSizeFixed64List(int v, List list0, boolean z) {
    }

    static int computeSizeFixed64ListNoTag(List list0) {
        return list0.size() * 8;
    }

    static int computeSizeGroupList(int v, List list0) {
    }

    static int computeSizeGroupList(int v, List list0, Schema schema0) {
    }

    static int computeSizeInt32List(int v, List list0, boolean z) {
    }

    static int computeSizeInt32ListNoTag(List list0) {
    }

    static int computeSizeInt64List(int v, List list0, boolean z) {
    }

    static int computeSizeInt64ListNoTag(List list0) {
    }

    static int computeSizeMessage(int v, Object object0, Schema schema0) {
        return (object0 instanceof LazyFieldLite) ? CodedOutputStream.computeLazyFieldSize(v, ((LazyFieldLite)object0)) : CodedOutputStream.computeMessageSize(v, ((MessageLite)object0), schema0);
    }

    static int computeSizeMessageList(int v, List list0) {
    }

    static int computeSizeMessageList(int v, List list0, Schema schema0) {
    }

    static int computeSizeSInt32List(int v, List list0, boolean z) {
    }

    static int computeSizeSInt32ListNoTag(List list0) {
    }

    static int computeSizeSInt64List(int v, List list0, boolean z) {
    }

    static int computeSizeSInt64ListNoTag(List list0) {
        int v2;
        int v = list0.size();
        int v1 = 0;
        if(v == 0) {
            return 0;
        }
        if((list0 instanceof LongArrayList)) {
            v2 = 0;
            while(v1 < v) {
                v2 += CodedOutputStream.computeSInt64SizeNoTag(((LongArrayList)list0).getLong(v1));
                ++v1;
            }
        }
        else {
            v2 = 0;
            while(v1 < v) {
                v2 += CodedOutputStream.computeSInt64SizeNoTag(((Long)list0.get(v1)).longValue());
                ++v1;
            }
        }
        return v2;
    }

    static int computeSizeStringList(int v, List list0) {
    }

    static int computeSizeUInt32List(int v, List list0, boolean z) {
    }

    static int computeSizeUInt32ListNoTag(List list0) {
    }

    static int computeSizeUInt64List(int v, List list0, boolean z) {
        int v1 = list0.size();
        if(v1 == 0) {
            return 0;
        }
        int v2 = SchemaUtil.computeSizeUInt64ListNoTag(list0);
        return z ? CodedOutputStream.computeTagSize(v) + CodedOutputStream.computeLengthDelimitedFieldSize(v2) : v2 + v1 * CodedOutputStream.computeTagSize(v);
    }

    static int computeSizeUInt64ListNoTag(List list0) {
    }

    static Object filterUnknownEnumList(int v, List list0, EnumLiteMap internal$EnumLiteMap0, Object object0, UnknownFieldSchema unknownFieldSchema0) {
    }

    static Object filterUnknownEnumList(int v, List list0, EnumVerifier internal$EnumVerifier0, Object object0, UnknownFieldSchema unknownFieldSchema0) {
        Object object1;
        if(internal$EnumVerifier0 == null) {
            return object0;
        }
        if((list0 instanceof RandomAccess)) {
            int v1 = list0.size();
            object1 = object0;
            int v3 = 0;
            for(int v2 = 0; v2 < v1; ++v2) {
                int v4 = (int)(((Integer)list0.get(v2)));
                if(internal$EnumVerifier0.isInRange(v4)) {
                    if(v2 != v3) {
                        list0.set(v3, Integer.valueOf(v4));
                    }
                    ++v3;
                }
                else {
                    object1 = SchemaUtil.storeUnknownEnum(v, v4, object1, unknownFieldSchema0);
                }
            }
            if(v3 != v1) {
                list0.subList(v3, v1).clear();
                return object1;
            }
        }
        else {
            object1 = object0;
            Iterator iterator0 = list0.iterator();
            while(iterator0.hasNext()) {
                Object object2 = iterator0.next();
                int v5 = (int)(((Integer)object2));
                if(internal$EnumVerifier0.isInRange(v5)) {
                    continue;
                }
                object0 = SchemaUtil.storeUnknownEnum(v, v5, object1, unknownFieldSchema0);
                iterator0.remove();
                object1 = object0;
            }
        }
        return object1;
    }

    private static Class getGeneratedMessageClass() {
    }

    static Object getMapDefaultEntry(Class class0, String s) {
        try {
            Field[] arr_field = Class.forName((class0.getName() + "$" + SchemaUtil.toCamelCase(s, true) + "DefaultEntryHolder")).getDeclaredFields();
            if(arr_field.length == 1) {
                return UnsafeUtil.getStaticObject(arr_field[0]);
            }
            throw new IllegalStateException("Unable to look up map field default entry holder class for " + s + " in " + class0.getName());
        }
        catch(Throwable throwable0) {
            throw new RuntimeException(throwable0);
        }
    }

    private static UnknownFieldSchema getUnknownFieldSetSchema(boolean z) {
    }

    private static Class getUnknownFieldSetSchemaClass() {
    }

    static void mergeExtensions(ExtensionSchema extensionSchema0, Object object0, Object object1) {
    }

    static void mergeMap(MapFieldSchema mapFieldSchema0, Object object0, Object object1, long v) {
    }

    static void mergeUnknownFields(UnknownFieldSchema unknownFieldSchema0, Object object0, Object object1) {
    }

    public static UnknownFieldSchema proto2UnknownFieldSetSchema() {
        return SchemaUtil.PROTO2_UNKNOWN_FIELD_SET_SCHEMA;
    }

    public static UnknownFieldSchema proto3UnknownFieldSetSchema() {
    }

    public static void requireGeneratedMessage(Class class0) {
    }

    static boolean safeEquals(Object object0, Object object1) {
        return object0 == object1 || object0 != null && (object0.equals(object1));
    }

    public static boolean shouldUseTableSwitch(int v, int v1, int v2) {
    }

    public static boolean shouldUseTableSwitch(FieldInfo[] arr_fieldInfo) {
        return arr_fieldInfo.length == 0 ? false : SchemaUtil.shouldUseTableSwitch(arr_fieldInfo[0].getFieldNumber(), arr_fieldInfo[arr_fieldInfo.length - 1].getFieldNumber(), arr_fieldInfo.length);
    }

    static Object storeUnknownEnum(int v, int v1, Object object0, UnknownFieldSchema unknownFieldSchema0) {
    }

    static String toCamelCase(String s, boolean z) {
    }

    public static UnknownFieldSchema unknownFieldSetLiteSchema() {
    }

    public static void writeBool(int v, boolean z, Writer writer0) throws IOException {
    }

    public static void writeBoolList(int v, List list0, Writer writer0, boolean z) throws IOException {
    }

    public static void writeBytes(int v, ByteString byteString0, Writer writer0) throws IOException {
    }

    public static void writeBytesList(int v, List list0, Writer writer0) throws IOException {
    }

    public static void writeDouble(int v, double f, Writer writer0) throws IOException {
    }

    public static void writeDoubleList(int v, List list0, Writer writer0, boolean z) throws IOException {
    }

    public static void writeEnum(int v, int v1, Writer writer0) throws IOException {
    }

    public static void writeEnumList(int v, List list0, Writer writer0, boolean z) throws IOException {
    }

    public static void writeFixed32(int v, int v1, Writer writer0) throws IOException {
    }

    public static void writeFixed32List(int v, List list0, Writer writer0, boolean z) throws IOException {
    }

    public static void writeFixed64(int v, long v1, Writer writer0) throws IOException {
    }

    public static void writeFixed64List(int v, List list0, Writer writer0, boolean z) throws IOException {
    }

    public static void writeFloat(int v, float f, Writer writer0) throws IOException {
    }

    public static void writeFloatList(int v, List list0, Writer writer0, boolean z) throws IOException {
    }

    public static void writeGroupList(int v, List list0, Writer writer0) throws IOException {
    }

    public static void writeGroupList(int v, List list0, Writer writer0, Schema schema0) throws IOException {
    }

    public static void writeInt32(int v, int v1, Writer writer0) throws IOException {
    }

    public static void writeInt32List(int v, List list0, Writer writer0, boolean z) throws IOException {
    }

    public static void writeInt64(int v, long v1, Writer writer0) throws IOException {
        if(v1 != 0L) {
            writer0.writeInt64(v, v1);
        }
    }

    public static void writeInt64List(int v, List list0, Writer writer0, boolean z) throws IOException {
    }

    public static void writeLazyFieldList(int v, List list0, Writer writer0) throws IOException {
    }

    public static void writeMessage(int v, Object object0, Writer writer0) throws IOException {
    }

    public static void writeMessageList(int v, List list0, Writer writer0) throws IOException {
    }

    public static void writeMessageList(int v, List list0, Writer writer0, Schema schema0) throws IOException {
    }

    public static void writeSFixed32(int v, int v1, Writer writer0) throws IOException {
        if(v1 != 0) {
            writer0.writeSFixed32(v, v1);
        }
    }

    public static void writeSFixed32List(int v, List list0, Writer writer0, boolean z) throws IOException {
    }

    public static void writeSFixed64(int v, long v1, Writer writer0) throws IOException {
    }

    public static void writeSFixed64List(int v, List list0, Writer writer0, boolean z) throws IOException {
    }

    public static void writeSInt32(int v, int v1, Writer writer0) throws IOException {
    }

    public static void writeSInt32List(int v, List list0, Writer writer0, boolean z) throws IOException {
        if(list0 != null && !list0.isEmpty()) {
            writer0.writeSInt32List(v, list0, z);
        }
    }

    public static void writeSInt64(int v, long v1, Writer writer0) throws IOException {
    }

    public static void writeSInt64List(int v, List list0, Writer writer0, boolean z) throws IOException {
        if(list0 != null && !list0.isEmpty()) {
            writer0.writeSInt64List(v, list0, z);
        }
    }

    public static void writeString(int v, Object object0, Writer writer0) throws IOException {
    }

    private static void writeStringInternal(int v, String s, Writer writer0) throws IOException {
    }

    public static void writeStringList(int v, List list0, Writer writer0) throws IOException {
    }

    public static void writeUInt32(int v, int v1, Writer writer0) throws IOException {
    }

    public static void writeUInt32List(int v, List list0, Writer writer0, boolean z) throws IOException {
    }

    public static void writeUInt64(int v, long v1, Writer writer0) throws IOException {
        if(v1 != 0L) {
            writer0.writeUInt64(v, v1);
        }
    }

    public static void writeUInt64List(int v, List list0, Writer writer0, boolean z) throws IOException {
        if(list0 != null && !list0.isEmpty()) {
            writer0.writeUInt64List(v, list0, z);
        }
    }
}

