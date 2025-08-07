package com.google.protobuf;

import java.io.IOException;

final class ArrayDecoders {
    static final class Registers {
        public final ExtensionRegistryLite extensionRegistry;
        public int int1;
        public long long1;
        public Object object1;

        Registers() {
            this.extensionRegistry = ExtensionRegistryLite.getEmptyRegistry();
        }

        Registers(ExtensionRegistryLite extensionRegistryLite0) {
        }
    }

    static int decodeBoolList(int v, byte[] arr_b, int v1, int v2, ProtobufList internal$ProtobufList0, Registers arrayDecoders$Registers0) {
    }

    static int decodeBytes(byte[] arr_b, int v, Registers arrayDecoders$Registers0) throws InvalidProtocolBufferException {
    }

    static int decodeBytesList(int v, byte[] arr_b, int v1, int v2, ProtobufList internal$ProtobufList0, Registers arrayDecoders$Registers0) throws InvalidProtocolBufferException {
    }

    static double decodeDouble(byte[] arr_b, int v) {
    }

    static int decodeDoubleList(int v, byte[] arr_b, int v1, int v2, ProtobufList internal$ProtobufList0, Registers arrayDecoders$Registers0) {
        ((DoubleArrayList)internal$ProtobufList0).addDouble(ArrayDecoders.decodeDouble(arr_b, v1));
        int v3;
        for(v3 = v1 + 8; v3 < v2; v3 = v4 + 8) {
            int v4 = ArrayDecoders.decodeVarint32(arr_b, v3, arrayDecoders$Registers0);
            if(v != arrayDecoders$Registers0.int1) {
                return v3;
            }
            ((DoubleArrayList)internal$ProtobufList0).addDouble(ArrayDecoders.decodeDouble(arr_b, v4));
        }
        return v3;
    }

    static int decodeExtension(int v, byte[] arr_b, int v1, int v2, ExtendableMessage generatedMessageLite$ExtendableMessage0, GeneratedExtension generatedMessageLite$GeneratedExtension0, UnknownFieldSchema unknownFieldSchema0, Registers arrayDecoders$Registers0) throws IOException {
    }

    static int decodeExtensionOrUnknownField(int v, byte[] arr_b, int v1, int v2, Object object0, MessageLite messageLite0, UnknownFieldSchema unknownFieldSchema0, Registers arrayDecoders$Registers0) throws IOException {
    }

    static int decodeFixed32(byte[] arr_b, int v) {
    }

    static int decodeFixed32List(int v, byte[] arr_b, int v1, int v2, ProtobufList internal$ProtobufList0, Registers arrayDecoders$Registers0) {
    }

    static long decodeFixed64(byte[] arr_b, int v) {
    }

    static int decodeFixed64List(int v, byte[] arr_b, int v1, int v2, ProtobufList internal$ProtobufList0, Registers arrayDecoders$Registers0) {
        ((LongArrayList)internal$ProtobufList0).addLong(ArrayDecoders.decodeFixed64(arr_b, v1));
        int v3;
        for(v3 = v1 + 8; v3 < v2; v3 = v4 + 8) {
            int v4 = ArrayDecoders.decodeVarint32(arr_b, v3, arrayDecoders$Registers0);
            if(v != arrayDecoders$Registers0.int1) {
                return v3;
            }
            ((LongArrayList)internal$ProtobufList0).addLong(ArrayDecoders.decodeFixed64(arr_b, v4));
        }
        return v3;
    }

    static float decodeFloat(byte[] arr_b, int v) {
    }

    static int decodeFloatList(int v, byte[] arr_b, int v1, int v2, ProtobufList internal$ProtobufList0, Registers arrayDecoders$Registers0) {
        ((FloatArrayList)internal$ProtobufList0).addFloat(ArrayDecoders.decodeFloat(arr_b, v1));
        int v3;
        for(v3 = v1 + 4; v3 < v2; v3 = v4 + 4) {
            int v4 = ArrayDecoders.decodeVarint32(arr_b, v3, arrayDecoders$Registers0);
            if(v != arrayDecoders$Registers0.int1) {
                return v3;
            }
            ((FloatArrayList)internal$ProtobufList0).addFloat(ArrayDecoders.decodeFloat(arr_b, v4));
        }
        return v3;
    }

    static int decodeGroupField(Schema schema0, byte[] arr_b, int v, int v1, int v2, Registers arrayDecoders$Registers0) throws IOException {
    }

    static int decodeGroupList(Schema schema0, int v, byte[] arr_b, int v1, int v2, ProtobufList internal$ProtobufList0, Registers arrayDecoders$Registers0) throws IOException {
        int v3 = v & -8 | 4;
        int v4 = ArrayDecoders.decodeGroupField(schema0, arr_b, v1, v2, v3, arrayDecoders$Registers0);
        internal$ProtobufList0.add(arrayDecoders$Registers0.object1);
        while(v4 < v2) {
            int v5 = ArrayDecoders.decodeVarint32(arr_b, v4, arrayDecoders$Registers0);
            if(v != arrayDecoders$Registers0.int1) {
                return v4;
            }
            v4 = ArrayDecoders.decodeGroupField(schema0, arr_b, v5, v2, v3, arrayDecoders$Registers0);
            internal$ProtobufList0.add(arrayDecoders$Registers0.object1);
        }
        return v4;
    }

    static int decodeMessageField(Schema schema0, byte[] arr_b, int v, int v1, Registers arrayDecoders$Registers0) throws IOException {
    }

    static int decodeMessageList(Schema schema0, int v, byte[] arr_b, int v1, int v2, ProtobufList internal$ProtobufList0, Registers arrayDecoders$Registers0) throws IOException {
        int v3 = ArrayDecoders.decodeMessageField(schema0, arr_b, v1, v2, arrayDecoders$Registers0);
        internal$ProtobufList0.add(arrayDecoders$Registers0.object1);
        while(v3 < v2) {
            int v4 = ArrayDecoders.decodeVarint32(arr_b, v3, arrayDecoders$Registers0);
            if(v != arrayDecoders$Registers0.int1) {
                return v3;
            }
            v3 = ArrayDecoders.decodeMessageField(schema0, arr_b, v4, v2, arrayDecoders$Registers0);
            internal$ProtobufList0.add(arrayDecoders$Registers0.object1);
        }
        return v3;
    }

    static int decodePackedBoolList(byte[] arr_b, int v, ProtobufList internal$ProtobufList0, Registers arrayDecoders$Registers0) throws IOException {
    }

    static int decodePackedDoubleList(byte[] arr_b, int v, ProtobufList internal$ProtobufList0, Registers arrayDecoders$Registers0) throws IOException {
    }

    static int decodePackedFixed32List(byte[] arr_b, int v, ProtobufList internal$ProtobufList0, Registers arrayDecoders$Registers0) throws IOException {
    }

    static int decodePackedFixed64List(byte[] arr_b, int v, ProtobufList internal$ProtobufList0, Registers arrayDecoders$Registers0) throws IOException {
    }

    static int decodePackedFloatList(byte[] arr_b, int v, ProtobufList internal$ProtobufList0, Registers arrayDecoders$Registers0) throws IOException {
    }

    static int decodePackedSInt32List(byte[] arr_b, int v, ProtobufList internal$ProtobufList0, Registers arrayDecoders$Registers0) throws IOException {
    }

    static int decodePackedSInt64List(byte[] arr_b, int v, ProtobufList internal$ProtobufList0, Registers arrayDecoders$Registers0) throws IOException {
    }

    static int decodePackedVarint32List(byte[] arr_b, int v, ProtobufList internal$ProtobufList0, Registers arrayDecoders$Registers0) throws IOException {
    }

    static int decodePackedVarint64List(byte[] arr_b, int v, ProtobufList internal$ProtobufList0, Registers arrayDecoders$Registers0) throws IOException {
        int v1 = ArrayDecoders.decodeVarint32(arr_b, v, arrayDecoders$Registers0);
        int v2 = arrayDecoders$Registers0.int1 + v1;
        while(v1 < v2) {
            v1 = ArrayDecoders.decodeVarint64(arr_b, v1, arrayDecoders$Registers0);
            ((LongArrayList)internal$ProtobufList0).addLong(arrayDecoders$Registers0.long1);
        }
        if(v1 == v2) {
            return v1;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    static int decodeSInt32List(int v, byte[] arr_b, int v1, int v2, ProtobufList internal$ProtobufList0, Registers arrayDecoders$Registers0) {
    }

    static int decodeSInt64List(int v, byte[] arr_b, int v1, int v2, ProtobufList internal$ProtobufList0, Registers arrayDecoders$Registers0) {
    }

    static int decodeString(byte[] arr_b, int v, Registers arrayDecoders$Registers0) throws InvalidProtocolBufferException {
    }

    static int decodeStringList(int v, byte[] arr_b, int v1, int v2, ProtobufList internal$ProtobufList0, Registers arrayDecoders$Registers0) throws InvalidProtocolBufferException {
        int v3 = ArrayDecoders.decodeVarint32(arr_b, v1, arrayDecoders$Registers0);
        int v4 = arrayDecoders$Registers0.int1;
        if(v4 >= 0) {
            if(v4 == 0) {
                internal$ProtobufList0.add("");
            }
            else {
                internal$ProtobufList0.add(new String(arr_b, v3, v4, Internal.UTF_8));
            label_7:
                v3 += v4;
            }
            while(v3 < v2) {
                int v5 = ArrayDecoders.decodeVarint32(arr_b, v3, arrayDecoders$Registers0);
                if(v != arrayDecoders$Registers0.int1) {
                    return v3;
                }
                v3 = ArrayDecoders.decodeVarint32(arr_b, v5, arrayDecoders$Registers0);
                v4 = arrayDecoders$Registers0.int1;
                if(v4 >= 0) {
                    if(v4 == 0) {
                        internal$ProtobufList0.add("");
                        continue;
                    }
                    internal$ProtobufList0.add(new String(arr_b, v3, v4, Internal.UTF_8));
                    goto label_7;
                }
                throw InvalidProtocolBufferException.negativeSize();
            }
            return v3;
        }
        throw InvalidProtocolBufferException.negativeSize();
    }

    static int decodeStringListRequireUtf8(int v, byte[] arr_b, int v1, int v2, ProtobufList internal$ProtobufList0, Registers arrayDecoders$Registers0) throws InvalidProtocolBufferException {
    }

    static int decodeStringRequireUtf8(byte[] arr_b, int v, Registers arrayDecoders$Registers0) throws InvalidProtocolBufferException {
    }

    static int decodeUnknownField(int v, byte[] arr_b, int v1, int v2, UnknownFieldSetLite unknownFieldSetLite0, Registers arrayDecoders$Registers0) throws InvalidProtocolBufferException {
    }

    static int decodeVarint32(int v, byte[] arr_b, int v1, Registers arrayDecoders$Registers0) {
    }

    static int decodeVarint32(byte[] arr_b, int v, Registers arrayDecoders$Registers0) {
        int v1 = arr_b[v];
        if(v1 >= 0) {
            arrayDecoders$Registers0.int1 = v1;
            return v + 1;
        }
        return ArrayDecoders.decodeVarint32(v1, arr_b, v + 1, arrayDecoders$Registers0);
    }

    static int decodeVarint32List(int v, byte[] arr_b, int v1, int v2, ProtobufList internal$ProtobufList0, Registers arrayDecoders$Registers0) {
    }

    static int decodeVarint64(long v, byte[] arr_b, int v1, Registers arrayDecoders$Registers0) {
    }

    static int decodeVarint64(byte[] arr_b, int v, Registers arrayDecoders$Registers0) {
    }

    static int decodeVarint64List(int v, byte[] arr_b, int v1, int v2, ProtobufList internal$ProtobufList0, Registers arrayDecoders$Registers0) {
    }

    static int skipField(int v, byte[] arr_b, int v1, int v2, Registers arrayDecoders$Registers0) throws InvalidProtocolBufferException {
        if(v >>> 3 != 0) {
            switch(v & 7) {
                case 0: {
                    return ArrayDecoders.decodeVarint64(arr_b, v1, arrayDecoders$Registers0);
                }
                case 1: {
                    return v1 + 8;
                }
                case 2: {
                    return ArrayDecoders.decodeVarint32(arr_b, v1, arrayDecoders$Registers0) + arrayDecoders$Registers0.int1;
                }
                case 3: {
                    int v3 = v & -8 | 4;
                    int v4 = 0;
                    while(v1 < v2) {
                        v1 = ArrayDecoders.decodeVarint32(arr_b, v1, arrayDecoders$Registers0);
                        v4 = arrayDecoders$Registers0.int1;
                        if(v4 == v3) {
                            break;
                        }
                        v1 = ArrayDecoders.skipField(v4, arr_b, v1, v2, arrayDecoders$Registers0);
                    }
                    if(v1 <= v2 && v4 == v3) {
                        return v1;
                    }
                    throw InvalidProtocolBufferException.parseFailure();
                }
                case 5: {
                    break;
                }
                default: {
                    throw InvalidProtocolBufferException.invalidTag();
                }
            }
            return v1 + 4;
        }
        throw InvalidProtocolBufferException.invalidTag();
    }

    class com.google.protobuf.ArrayDecoders.1 {
        static final int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
        }
    }

}

