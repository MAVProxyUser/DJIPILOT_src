package com.google.protobuf;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import sun.misc.Unsafe;

final class MessageSchema implements Schema {
    private static final int[] EMPTY_INT_ARRAY;
    private static final int ENFORCE_UTF8_MASK;
    private static final int FIELD_TYPE_MASK;
    private static final int INTS_PER_FIELD;
    private static final int OFFSET_BITS;
    private static final int OFFSET_MASK;
    static final int ONEOF_TYPE_OFFSET;
    private static final int REQUIRED_MASK;
    private static final Unsafe UNSAFE;
    private final int[] buffer;
    private final int checkInitializedCount;
    private final MessageLite defaultInstance;
    private final ExtensionSchema extensionSchema;
    private final boolean hasExtensions;
    private final int[] intArray;
    private final ListFieldSchema listFieldSchema;
    private final boolean lite;
    private final MapFieldSchema mapFieldSchema;
    private final int maxFieldNumber;
    private final int minFieldNumber;
    private final NewInstanceSchema newInstanceSchema;
    private final Object[] objects;
    private final boolean proto3;
    private final int repeatedFieldOffsetStart;
    private final UnknownFieldSchema unknownFieldSchema;
    private final boolean useCachedSizeField;

    static {
    }

    private MessageSchema(int[] arr_v, Object[] arr_object, int v, int v1, MessageLite messageLite0, boolean z, boolean z1, int[] arr_v1, int v2, int v3, NewInstanceSchema newInstanceSchema0, ListFieldSchema listFieldSchema0, UnknownFieldSchema unknownFieldSchema0, ExtensionSchema extensionSchema0, MapFieldSchema mapFieldSchema0) {
    }

    private boolean arePresentForEquals(Object object0, Object object1, int v) {
        return this.isFieldPresent(object0, v) == this.isFieldPresent(object1, v);
    }

    private static boolean booleanAt(Object object0, long v) {
    }

    private int decodeMapEntry(byte[] arr_b, int v, int v1, Metadata mapEntryLite$Metadata0, Map map0, Registers arrayDecoders$Registers0) throws IOException {
    }

    private int decodeMapEntryValue(byte[] arr_b, int v, int v1, FieldType wireFormat$FieldType0, Class class0, Registers arrayDecoders$Registers0) throws IOException {
        int v2;
        switch(com.google.protobuf.MessageSchema.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[wireFormat$FieldType0.ordinal()]) {
            case 1: {
                v2 = ArrayDecoders.decodeVarint64(arr_b, v, arrayDecoders$Registers0);
                arrayDecoders$Registers0.object1 = Boolean.valueOf(arrayDecoders$Registers0.long1 != 0L);
                return v2;
            }
            case 2: {
                return ArrayDecoders.decodeBytes(arr_b, v, arrayDecoders$Registers0);
            }
            case 3: {
                arrayDecoders$Registers0.object1 = ArrayDecoders.decodeDouble(arr_b, v);
                return v + 8;
            }
            case 4: 
            case 5: {
                arrayDecoders$Registers0.object1 = ArrayDecoders.decodeFixed32(arr_b, v);
                return v + 4;
            }
            case 6: 
            case 7: {
                arrayDecoders$Registers0.object1 = ArrayDecoders.decodeFixed64(arr_b, v);
                return v + 8;
            }
            case 8: {
                arrayDecoders$Registers0.object1 = ArrayDecoders.decodeFloat(arr_b, v);
                return v + 4;
            }
            case 9: 
            case 10: 
            case 11: {
                v2 = ArrayDecoders.decodeVarint32(arr_b, v, arrayDecoders$Registers0);
                arrayDecoders$Registers0.object1 = (int)arrayDecoders$Registers0.int1;
                return v2;
            }
            case 12: 
            case 13: {
                v2 = ArrayDecoders.decodeVarint64(arr_b, v, arrayDecoders$Registers0);
                arrayDecoders$Registers0.object1 = (long)arrayDecoders$Registers0.long1;
                return v2;
            }
            case 14: {
                return ArrayDecoders.decodeMessageField(Protobuf.getInstance().schemaFor(class0), arr_b, v, v1, arrayDecoders$Registers0);
            }
            case 15: {
                v2 = ArrayDecoders.decodeVarint32(arr_b, v, arrayDecoders$Registers0);
                arrayDecoders$Registers0.object1 = CodedInputStream.decodeZigZag32(arrayDecoders$Registers0.int1);
                return v2;
            }
            case 16: {
                v2 = ArrayDecoders.decodeVarint64(arr_b, v, arrayDecoders$Registers0);
                arrayDecoders$Registers0.object1 = CodedInputStream.decodeZigZag64(arrayDecoders$Registers0.long1);
                return v2;
            }
            case 17: {
                return ArrayDecoders.decodeStringRequireUtf8(arr_b, v, arrayDecoders$Registers0);
            }
            default: {
                throw new RuntimeException("unsupported field type.");
            }
        }
    }

    private static double doubleAt(Object object0, long v) {
    }

    private boolean equals(Object object0, Object object1, int v) {
    }

    @Override  // com.google.protobuf.Schema
    public boolean equals(Object object0, Object object1) {
        for(int v = 0; v < this.buffer.length; v += 3) {
            if(!this.equals(object0, object1, v)) {
                return false;
            }
        }
        if(!this.unknownFieldSchema.getFromMessage(object0).equals(this.unknownFieldSchema.getFromMessage(object1))) {
            return false;
        }
        return this.hasExtensions ? this.extensionSchema.getExtensions(object0).equals(this.extensionSchema.getExtensions(object1)) : true;
    }

    private final Object filterMapUnknownEnumValues(Object object0, int v, Object object1, UnknownFieldSchema unknownFieldSchema0) {
    }

    private final Object filterUnknownEnumMap(int v, int v1, Map map0, EnumVerifier internal$EnumVerifier0, Object object0, UnknownFieldSchema unknownFieldSchema0) {
    }

    private static float floatAt(Object object0, long v) {
    }

    private EnumVerifier getEnumFieldVerifier(int v) {
    }

    private Object getMapFieldDefaultEntry(int v) {
    }

    private Schema getMessageFieldSchema(int v) {
    }

    static UnknownFieldSetLite getMutableUnknownFields(Object object0) {
        UnknownFieldSetLite unknownFieldSetLite0 = ((GeneratedMessageLite)object0).unknownFields;
        if(unknownFieldSetLite0 == UnknownFieldSetLite.getDefaultInstance()) {
            unknownFieldSetLite0 = UnknownFieldSetLite.newInstance();
            ((GeneratedMessageLite)object0).unknownFields = unknownFieldSetLite0;
        }
        return unknownFieldSetLite0;
    }

    int getSchemaSize() {
        return this.buffer.length * 3;
    }

    @Override  // com.google.protobuf.Schema
    public int getSerializedSize(Object object0) {
    }

    private int getSerializedSizeProto2(Object object0) {
    }

    private int getSerializedSizeProto3(Object object0) {
    }

    private int getUnknownFieldsSerializedSize(UnknownFieldSchema unknownFieldSchema0, Object object0) {
    }

    @Override  // com.google.protobuf.Schema
    public int hashCode(Object object0) {
    }

    private static int intAt(Object object0, long v) {
    }

    private static boolean isEnforceUtf8(int v) {
        return (v & 0x20000000) != 0;
    }

    private boolean isFieldPresent(Object object0, int v) {
    }

    private boolean isFieldPresent(Object object0, int v, int v1, int v2) {
        return this.proto3 ? this.isFieldPresent(object0, v) : (v1 & v2) != 0;
    }

    private static boolean isInitialized(Object object0, int v, Schema schema0) {
    }

    @Override  // com.google.protobuf.Schema
    public final boolean isInitialized(Object object0) {
    }

    private boolean isListInitialized(Object object0, int v, int v1) {
    }

    private boolean isMapInitialized(Object object0, int v, int v1) {
    }

    private boolean isOneofCaseEqual(Object object0, Object object1, int v) {
        long v1 = (long)(this.presenceMaskAndOffsetAt(v) & 0xFFFFF);
        return UnsafeUtil.getInt(object0, v1) == UnsafeUtil.getInt(object1, v1);
    }

    private boolean isOneofPresent(Object object0, int v, int v1) {
        return UnsafeUtil.getInt(object0, ((long)(this.presenceMaskAndOffsetAt(v1) & 0xFFFFF))) == v;
    }

    private static boolean isRequired(int v) {
    }

    private static List listAt(Object object0, long v) {
    }

    private static long longAt(Object object0, long v) {
    }

    @Override  // com.google.protobuf.Schema
    public void makeImmutable(Object object0) {
        int v1;
        for(int v = this.checkInitializedCount; true; ++v) {
            v1 = this.repeatedFieldOffsetStart;
            if(v >= v1) {
                break;
            }
            long v2 = MessageSchema.offset(this.typeAndOffsetAt(this.intArray[v]));
            Object object1 = UnsafeUtil.getObject(object0, v2);
            if(object1 != null) {
                UnsafeUtil.putObject(object0, v2, this.mapFieldSchema.toImmutable(object1));
            }
        }
        while(v1 < this.intArray.length) {
            this.listFieldSchema.makeImmutableListAt(object0, ((long)this.intArray[v1]));
            ++v1;
        }
        this.unknownFieldSchema.makeImmutable(object0);
        if(this.hasExtensions) {
            this.extensionSchema.makeImmutable(object0);
        }
    }

    @Override  // com.google.protobuf.Schema
    public void mergeFrom(Object object0, Reader reader0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    @Override  // com.google.protobuf.Schema
    public void mergeFrom(Object object0, Object object1) {
    }

    @Override  // com.google.protobuf.Schema
    public void mergeFrom(Object object0, byte[] arr_b, int v, int v1, Registers arrayDecoders$Registers0) throws IOException {
    }

    private void mergeFromHelper(UnknownFieldSchema unknownFieldSchema0, ExtensionSchema extensionSchema0, Object object0, Reader reader0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    private final void mergeMap(Object object0, int v, Object object1, ExtensionRegistryLite extensionRegistryLite0, Reader reader0) throws IOException {
    }

    private void mergeMessage(Object object0, Object object1, int v) {
    }

    private void mergeOneofMessage(Object object0, Object object1, int v) {
    }

    private void mergeSingleField(Object object0, Object object1, int v) {
    }

    @Override  // com.google.protobuf.Schema
    public Object newInstance() {
    }

    static MessageSchema newSchema(Class class0, MessageInfo messageInfo0, NewInstanceSchema newInstanceSchema0, ListFieldSchema listFieldSchema0, UnknownFieldSchema unknownFieldSchema0, ExtensionSchema extensionSchema0, MapFieldSchema mapFieldSchema0) {
    }

    static MessageSchema newSchemaForMessageInfo(StructuralMessageInfo structuralMessageInfo0, NewInstanceSchema newInstanceSchema0, ListFieldSchema listFieldSchema0, UnknownFieldSchema unknownFieldSchema0, ExtensionSchema extensionSchema0, MapFieldSchema mapFieldSchema0) {
        int v10;
        int v1;
        int v;
        boolean z = structuralMessageInfo0.getSyntax() == ProtoSyntax.PROTO3;
        FieldInfo[] arr_fieldInfo = structuralMessageInfo0.getFields();
        if(arr_fieldInfo.length == 0) {
            v = 0;
            v1 = 0;
        }
        else {
            v = arr_fieldInfo[0].getFieldNumber();
            v1 = arr_fieldInfo[arr_fieldInfo.length - 1].getFieldNumber();
        }
        int[] arr_v = new int[arr_fieldInfo.length * 3];
        Object[] arr_object = new Object[arr_fieldInfo.length * 2];
        int v3 = 0;
        int v4 = 0;
        for(int v2 = 0; v2 < arr_fieldInfo.length; ++v2) {
            FieldInfo fieldInfo0 = arr_fieldInfo[v2];
            if(fieldInfo0.getType() == com.google.protobuf.FieldType.MAP) {
                ++v3;
            }
            else if(fieldInfo0.getType().id() >= 18 && fieldInfo0.getType().id() <= 49) {
                ++v4;
            }
        }
        int[] arr_v1 = null;
        int[] arr_v2 = v3 <= 0 ? null : new int[v3];
        if(v4 > 0) {
            arr_v1 = new int[v4];
        }
        int[] arr_v3 = structuralMessageInfo0.getCheckInitialized() == null ? MessageSchema.EMPTY_INT_ARRAY : structuralMessageInfo0.getCheckInitialized();
        int v5 = 0;
        int v7 = 0;
        int v8 = 0;
        int v9 = 0;
        for(int v6 = 0; v5 < arr_fieldInfo.length; v6 = v10 + 3) {
            FieldInfo fieldInfo1 = arr_fieldInfo[v5];
            MessageSchema.storeFieldData(fieldInfo1, arr_v, v6, z, arr_object);
            if(v7 < arr_v3.length && arr_v3[v7] == fieldInfo1.getFieldNumber()) {
                arr_v3[v7] = v6;
                ++v7;
            }
            if(fieldInfo1.getType() == com.google.protobuf.FieldType.MAP) {
                arr_v2[v8] = v6;
                ++v8;
                v10 = v6;
            }
            else if(fieldInfo1.getType().id() >= 18 && fieldInfo1.getType().id() <= 49) {
                v10 = v6;
                arr_v1[v9] = (int)UnsafeUtil.objectFieldOffset(fieldInfo1.getField());
                ++v9;
            }
            else {
                v10 = v6;
            }
            ++v5;
        }
        if(arr_v2 == null) {
            arr_v2 = MessageSchema.EMPTY_INT_ARRAY;
        }
        if(arr_v1 == null) {
            arr_v1 = MessageSchema.EMPTY_INT_ARRAY;
        }
        int[] arr_v4 = new int[arr_v3.length + arr_v2.length + arr_v1.length];
        System.arraycopy(arr_v3, 0, arr_v4, 0, arr_v3.length);
        System.arraycopy(arr_v2, 0, arr_v4, arr_v3.length, arr_v2.length);
        System.arraycopy(arr_v1, 0, arr_v4, arr_v3.length + arr_v2.length, arr_v1.length);
        return new MessageSchema(arr_v, arr_object, v, v1, structuralMessageInfo0.getDefaultInstance(), z, true, arr_v4, arr_v3.length, arr_v3.length + arr_v2.length, newInstanceSchema0, listFieldSchema0, unknownFieldSchema0, extensionSchema0, mapFieldSchema0);
    }

    static MessageSchema newSchemaForRawMessageInfo(RawMessageInfo rawMessageInfo0, NewInstanceSchema newInstanceSchema0, ListFieldSchema listFieldSchema0, UnknownFieldSchema unknownFieldSchema0, ExtensionSchema extensionSchema0, MapFieldSchema mapFieldSchema0) {
    }

    private int numberAt(int v) {
        return this.buffer[v];
    }

    private static long offset(int v) {
    }

    private static boolean oneofBooleanAt(Object object0, long v) {
    }

    private static double oneofDoubleAt(Object object0, long v) {
    }

    private static float oneofFloatAt(Object object0, long v) {
    }

    private static int oneofIntAt(Object object0, long v) {
    }

    private static long oneofLongAt(Object object0, long v) {
    }

    private int parseMapField(Object object0, byte[] arr_b, int v, int v1, int v2, long v3, Registers arrayDecoders$Registers0) throws IOException {
    }

    private int parseOneofField(Object object0, byte[] arr_b, int v, int v1, int v2, int v3, int v4, int v5, int v6, long v7, int v8, Registers arrayDecoders$Registers0) throws IOException {
    }

    int parseProto2Message(Object object0, byte[] arr_b, int v, int v1, int v2, Registers arrayDecoders$Registers0) throws IOException {
    }

    private int parseProto3Message(Object object0, byte[] arr_b, int v, int v1, Registers arrayDecoders$Registers0) throws IOException {
    }

    private int parseRepeatedField(Object object0, byte[] arr_b, int v, int v1, int v2, int v3, int v4, int v5, long v6, int v7, long v8, Registers arrayDecoders$Registers0) throws IOException {
    }

    private int positionForFieldNumber(int v) {
    }

    private int positionForFieldNumber(int v, int v1) {
    }

    private int presenceMaskAndOffsetAt(int v) {
    }

    private void readGroupList(Object object0, long v, Reader reader0, Schema schema0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    private void readMessageList(Object object0, int v, Reader reader0, Schema schema0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    private void readString(Object object0, int v, Reader reader0) throws IOException {
    }

    private void readStringList(Object object0, int v, Reader reader0) throws IOException {
    }

    private static Field reflectField(Class class0, String s) {
    }

    private void setFieldPresent(Object object0, int v) {
    }

    private void setOneofPresent(Object object0, int v, int v1) {
    }

    private int slowPositionForFieldNumber(int v, int v1) {
        int v2 = this.buffer.length / 3 - 1;
        while(v1 <= v2) {
            int v3 = v2 + v1 >>> 1;
            int v4 = v3 * 3;
            int v5 = this.numberAt(v4);
            if(v == v5) {
                return v4;
            }
            if(v < v5) {
                v2 = v3 - 1;
                continue;
            }
            v1 = v3 + 1;
        }
        return -1;
    }

    private static void storeFieldData(FieldInfo fieldInfo0, int[] arr_v, int v, boolean z, Object[] arr_object) {
    }

    private static int type(int v) {
        return (v & 0xFF00000) >>> 20;
    }

    private int typeAndOffsetAt(int v) {
    }

    private void writeFieldsInAscendingOrderProto2(Object object0, Writer writer0) throws IOException {
    }

    private void writeFieldsInAscendingOrderProto3(Object object0, Writer writer0) throws IOException {
    }

    private void writeFieldsInDescendingOrder(Object object0, Writer writer0) throws IOException {
        Map.Entry map$Entry0;
        Iterator iterator0;
        this.writeUnknownInMessageTo(this.unknownFieldSchema, object0, writer0);
        if(this.hasExtensions) {
            FieldSet fieldSet0 = this.extensionSchema.getExtensions(object0);
            if(fieldSet0.isEmpty()) {
                goto label_8;
            }
            iterator0 = fieldSet0.descendingIterator();
            Object object1 = iterator0.next();
            map$Entry0 = (Map.Entry)object1;
        }
        else {
        label_8:
            iterator0 = null;
            map$Entry0 = null;
        }
        int v = this.buffer.length - 3;
        while(v >= 0) {
            int v1 = this.typeAndOffsetAt(v);
            int v2 = this.numberAt(v);
            while(map$Entry0 != null && this.extensionSchema.extensionNumber(map$Entry0) > v2) {
                this.extensionSchema.serializeExtension(writer0, map$Entry0);
                if(iterator0.hasNext()) {
                    Object object2 = iterator0.next();
                    map$Entry0 = (Map.Entry)object2;
                    continue;
                }
                map$Entry0 = null;
            }
            switch(MessageSchema.type(v1)) {
                case 0: {
                    if(this.isFieldPresent(object0, v)) {
                        writer0.writeDouble(v2, MessageSchema.doubleAt(object0, MessageSchema.offset(v1)));
                    }
                    break;
                }
                case 1: {
                    if(this.isFieldPresent(object0, v)) {
                        writer0.writeFloat(v2, MessageSchema.floatAt(object0, MessageSchema.offset(v1)));
                    }
                    break;
                }
                case 2: {
                    if(this.isFieldPresent(object0, v)) {
                        writer0.writeInt64(v2, MessageSchema.longAt(object0, MessageSchema.offset(v1)));
                    }
                    break;
                }
                case 3: {
                    if(this.isFieldPresent(object0, v)) {
                        writer0.writeUInt64(v2, MessageSchema.longAt(object0, MessageSchema.offset(v1)));
                    }
                    break;
                }
                case 4: {
                    if(this.isFieldPresent(object0, v)) {
                        writer0.writeInt32(v2, MessageSchema.intAt(object0, MessageSchema.offset(v1)));
                    }
                    break;
                }
                case 5: {
                    if(this.isFieldPresent(object0, v)) {
                        writer0.writeFixed64(v2, MessageSchema.longAt(object0, MessageSchema.offset(v1)));
                    }
                    break;
                }
                case 6: {
                    if(this.isFieldPresent(object0, v)) {
                        writer0.writeFixed32(v2, MessageSchema.intAt(object0, MessageSchema.offset(v1)));
                    }
                    break;
                }
                case 7: {
                    if(this.isFieldPresent(object0, v)) {
                        writer0.writeBool(v2, MessageSchema.booleanAt(object0, MessageSchema.offset(v1)));
                    }
                    break;
                }
                case 8: {
                    if(this.isFieldPresent(object0, v)) {
                        this.writeString(v2, UnsafeUtil.getObject(object0, MessageSchema.offset(v1)), writer0);
                    }
                    break;
                }
                case 9: {
                    if(this.isFieldPresent(object0, v)) {
                        Schema schema0 = this.getMessageFieldSchema(v);
                        writer0.writeMessage(v2, UnsafeUtil.getObject(object0, MessageSchema.offset(v1)), schema0);
                    }
                    break;
                }
                case 10: {
                    if(this.isFieldPresent(object0, v)) {
                        writer0.writeBytes(v2, ((ByteString)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))));
                    }
                    break;
                }
                case 11: {
                    if(this.isFieldPresent(object0, v)) {
                        writer0.writeUInt32(v2, MessageSchema.intAt(object0, MessageSchema.offset(v1)));
                    }
                    break;
                }
                case 12: {
                    if(this.isFieldPresent(object0, v)) {
                        writer0.writeEnum(v2, MessageSchema.intAt(object0, MessageSchema.offset(v1)));
                    }
                    break;
                }
                case 13: {
                    if(this.isFieldPresent(object0, v)) {
                        writer0.writeSFixed32(v2, MessageSchema.intAt(object0, MessageSchema.offset(v1)));
                    }
                    break;
                }
                case 14: {
                    if(this.isFieldPresent(object0, v)) {
                        writer0.writeSFixed64(v2, MessageSchema.longAt(object0, MessageSchema.offset(v1)));
                    }
                    break;
                }
                case 15: {
                    if(this.isFieldPresent(object0, v)) {
                        writer0.writeSInt32(v2, MessageSchema.intAt(object0, MessageSchema.offset(v1)));
                    }
                    break;
                }
                case 16: {
                    if(this.isFieldPresent(object0, v)) {
                        writer0.writeSInt64(v2, MessageSchema.longAt(object0, MessageSchema.offset(v1)));
                    }
                    break;
                }
                case 17: {
                    if(this.isFieldPresent(object0, v)) {
                        Schema schema1 = this.getMessageFieldSchema(v);
                        writer0.writeGroup(v2, UnsafeUtil.getObject(object0, MessageSchema.offset(v1)), schema1);
                    }
                    break;
                }
                case 18: {
                    SchemaUtil.writeDoubleList(this.numberAt(v), ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0, false);
                    break;
                }
                case 19: {
                    SchemaUtil.writeFloatList(this.numberAt(v), ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0, false);
                    break;
                }
                case 20: {
                    SchemaUtil.writeInt64List(this.numberAt(v), ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0, false);
                    break;
                }
                case 21: {
                    SchemaUtil.writeUInt64List(this.numberAt(v), ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0, false);
                    break;
                }
                case 22: {
                    SchemaUtil.writeInt32List(this.numberAt(v), ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0, false);
                    break;
                }
                case 23: {
                    SchemaUtil.writeFixed64List(this.numberAt(v), ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0, false);
                    break;
                }
                case 24: {
                    SchemaUtil.writeFixed32List(this.numberAt(v), ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0, false);
                    break;
                }
                case 25: {
                    SchemaUtil.writeBoolList(this.numberAt(v), ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0, false);
                    break;
                }
                case 26: {
                    SchemaUtil.writeStringList(this.numberAt(v), ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0);
                    break;
                }
                case 27: {
                    int v3 = this.numberAt(v);
                    Schema schema2 = this.getMessageFieldSchema(v);
                    SchemaUtil.writeMessageList(v3, ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0, schema2);
                    break;
                }
                case 28: {
                    SchemaUtil.writeBytesList(this.numberAt(v), ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0);
                    break;
                }
                case 29: {
                    SchemaUtil.writeUInt32List(this.numberAt(v), ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0, false);
                    break;
                }
                case 30: {
                    SchemaUtil.writeEnumList(this.numberAt(v), ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0, false);
                    break;
                }
                case 0x1F: {
                    SchemaUtil.writeSFixed32List(this.numberAt(v), ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0, false);
                    break;
                }
                case 0x20: {
                    SchemaUtil.writeSFixed64List(this.numberAt(v), ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0, false);
                    break;
                }
                case 33: {
                    SchemaUtil.writeSInt32List(this.numberAt(v), ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0, false);
                    break;
                }
                case 34: {
                    SchemaUtil.writeSInt64List(this.numberAt(v), ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0, false);
                    break;
                }
                case 35: {
                    SchemaUtil.writeDoubleList(this.numberAt(v), ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0, true);
                    break;
                }
                case 36: {
                    SchemaUtil.writeFloatList(this.numberAt(v), ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0, true);
                    break;
                }
                case 37: {
                    SchemaUtil.writeInt64List(this.numberAt(v), ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0, true);
                    break;
                }
                case 38: {
                    SchemaUtil.writeUInt64List(this.numberAt(v), ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0, true);
                    break;
                }
                case 39: {
                    SchemaUtil.writeInt32List(this.numberAt(v), ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0, true);
                    break;
                }
                case 40: {
                    SchemaUtil.writeFixed64List(this.numberAt(v), ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0, true);
                    break;
                }
                case 41: {
                    SchemaUtil.writeFixed32List(this.numberAt(v), ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0, true);
                    break;
                }
                case 42: {
                    SchemaUtil.writeBoolList(this.numberAt(v), ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0, true);
                    break;
                }
                case 43: {
                    SchemaUtil.writeUInt32List(this.numberAt(v), ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0, true);
                    break;
                }
                case 44: {
                    SchemaUtil.writeEnumList(this.numberAt(v), ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0, true);
                    break;
                }
                case 45: {
                    SchemaUtil.writeSFixed32List(this.numberAt(v), ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0, true);
                    break;
                }
                case 46: {
                    SchemaUtil.writeSFixed64List(this.numberAt(v), ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0, true);
                    break;
                }
                case 0x2F: {
                    SchemaUtil.writeSInt32List(this.numberAt(v), ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0, true);
                    break;
                }
                case 0x30: {
                    SchemaUtil.writeSInt64List(this.numberAt(v), ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0, true);
                    break;
                }
                case 49: {
                    int v4 = this.numberAt(v);
                    Schema schema3 = this.getMessageFieldSchema(v);
                    SchemaUtil.writeGroupList(v4, ((List)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))), writer0, schema3);
                    break;
                }
                case 50: {
                    this.writeMapHelper(writer0, v2, UnsafeUtil.getObject(object0, MessageSchema.offset(v1)), v);
                    break;
                }
                case 51: {
                    if(this.isOneofPresent(object0, v2, v)) {
                        writer0.writeDouble(v2, MessageSchema.oneofDoubleAt(object0, MessageSchema.offset(v1)));
                    }
                    break;
                }
                case 52: {
                    if(this.isOneofPresent(object0, v2, v)) {
                        writer0.writeFloat(v2, MessageSchema.oneofFloatAt(object0, MessageSchema.offset(v1)));
                    }
                    break;
                }
                case 53: {
                    if(this.isOneofPresent(object0, v2, v)) {
                        writer0.writeInt64(v2, MessageSchema.oneofLongAt(object0, MessageSchema.offset(v1)));
                    }
                    break;
                }
                case 54: {
                    if(this.isOneofPresent(object0, v2, v)) {
                        writer0.writeUInt64(v2, MessageSchema.oneofLongAt(object0, MessageSchema.offset(v1)));
                    }
                    break;
                }
                case 55: {
                    if(this.isOneofPresent(object0, v2, v)) {
                        writer0.writeInt32(v2, MessageSchema.oneofIntAt(object0, MessageSchema.offset(v1)));
                    }
                    break;
                }
                case 56: {
                    if(this.isOneofPresent(object0, v2, v)) {
                        writer0.writeFixed64(v2, MessageSchema.oneofLongAt(object0, MessageSchema.offset(v1)));
                    }
                    break;
                }
                case 57: {
                    if(this.isOneofPresent(object0, v2, v)) {
                        writer0.writeFixed32(v2, MessageSchema.oneofIntAt(object0, MessageSchema.offset(v1)));
                    }
                    break;
                }
                case 58: {
                    if(this.isOneofPresent(object0, v2, v)) {
                        writer0.writeBool(v2, MessageSchema.oneofBooleanAt(object0, MessageSchema.offset(v1)));
                    }
                    break;
                }
                case 59: {
                    if(this.isOneofPresent(object0, v2, v)) {
                        this.writeString(v2, UnsafeUtil.getObject(object0, MessageSchema.offset(v1)), writer0);
                    }
                    break;
                }
                case 60: {
                    if(this.isOneofPresent(object0, v2, v)) {
                        Schema schema4 = this.getMessageFieldSchema(v);
                        writer0.writeMessage(v2, UnsafeUtil.getObject(object0, MessageSchema.offset(v1)), schema4);
                    }
                    break;
                }
                case 61: {
                    if(this.isOneofPresent(object0, v2, v)) {
                        writer0.writeBytes(v2, ((ByteString)UnsafeUtil.getObject(object0, MessageSchema.offset(v1))));
                    }
                    break;
                }
                case 62: {
                    if(this.isOneofPresent(object0, v2, v)) {
                        writer0.writeUInt32(v2, MessageSchema.oneofIntAt(object0, MessageSchema.offset(v1)));
                    }
                    break;
                }
                case 0x3F: {
                    if(this.isOneofPresent(object0, v2, v)) {
                        writer0.writeEnum(v2, MessageSchema.oneofIntAt(object0, MessageSchema.offset(v1)));
                    }
                    break;
                }
                case 0x40: {
                    if(this.isOneofPresent(object0, v2, v)) {
                        writer0.writeSFixed32(v2, MessageSchema.oneofIntAt(object0, MessageSchema.offset(v1)));
                    }
                    break;
                }
                case 65: {
                    if(this.isOneofPresent(object0, v2, v)) {
                        writer0.writeSFixed64(v2, MessageSchema.oneofLongAt(object0, MessageSchema.offset(v1)));
                    }
                    break;
                }
                case 66: {
                    if(this.isOneofPresent(object0, v2, v)) {
                        writer0.writeSInt32(v2, MessageSchema.oneofIntAt(object0, MessageSchema.offset(v1)));
                    }
                    break;
                }
                case 67: {
                    if(this.isOneofPresent(object0, v2, v)) {
                        writer0.writeSInt64(v2, MessageSchema.oneofLongAt(object0, MessageSchema.offset(v1)));
                    }
                    break;
                }
                case 68: {
                    if(this.isOneofPresent(object0, v2, v)) {
                        Schema schema5 = this.getMessageFieldSchema(v);
                        writer0.writeGroup(v2, UnsafeUtil.getObject(object0, MessageSchema.offset(v1)), schema5);
                    }
                }
            }
            v += -3;
        }
        while(map$Entry0 != null) {
            this.extensionSchema.serializeExtension(writer0, map$Entry0);
            if(iterator0.hasNext()) {
                Object object3 = iterator0.next();
                map$Entry0 = (Map.Entry)object3;
                continue;
            }
            map$Entry0 = null;
        }
    }

    private void writeMapHelper(Writer writer0, int v, Object object0, int v1) throws IOException {
        if(object0 != null) {
            Object object1 = this.getMapFieldDefaultEntry(v1);
            writer0.writeMap(v, this.mapFieldSchema.forMapMetadata(object1), this.mapFieldSchema.forMapData(object0));
        }
    }

    private void writeString(int v, Object object0, Writer writer0) throws IOException {
    }

    @Override  // com.google.protobuf.Schema
    public void writeTo(Object object0, Writer writer0) throws IOException {
    }

    private void writeUnknownInMessageTo(UnknownFieldSchema unknownFieldSchema0, Object object0, Writer writer0) throws IOException {
    }

    class com.google.protobuf.MessageSchema.1 {
        static final int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
        }
    }

}

