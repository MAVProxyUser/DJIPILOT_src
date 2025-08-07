package com.google.protobuf;

import java.io.IOException;

public final class UnknownFieldSetLite {
    private static final UnknownFieldSetLite DEFAULT_INSTANCE;
    private static final int MIN_CAPACITY;
    private int count;
    private boolean isMutable;
    private int memoizedSerializedSize;
    private Object[] objects;
    private int[] tags;

    static {
    }

    private UnknownFieldSetLite() {
        this(0, new int[8], new Object[8], true);
    }

    private UnknownFieldSetLite(int v, int[] arr_v, Object[] arr_object, boolean z) {
    }

    void checkMutable() {
    }

    private void ensureCapacity() {
    }

    private static boolean equals(int[] arr_v, int[] arr_v1, int v) {
    }

    private static boolean equals(Object[] arr_object, Object[] arr_object1, int v) {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        return !(object0 instanceof UnknownFieldSetLite) ? false : this.count == ((UnknownFieldSetLite)object0).count && (UnknownFieldSetLite.equals(this.tags, ((UnknownFieldSetLite)object0).tags, this.count)) && (UnknownFieldSetLite.equals(this.objects, ((UnknownFieldSetLite)object0).objects, this.count));
    }

    public static UnknownFieldSetLite getDefaultInstance() {
    }

    public int getSerializedSize() {
    }

    public int getSerializedSizeAsMessageSet() {
        int v = this.memoizedSerializedSize;
        if(v != -1) {
            return v;
        }
        int v2 = 0;
        for(int v1 = 0; v1 < this.count; ++v1) {
            v2 += CodedOutputStream.computeRawMessageSetExtensionSize(WireFormat.getTagFieldNumber(this.tags[v1]), ((ByteString)this.objects[v1]));
        }
        this.memoizedSerializedSize = v2;
        return v2;
    }

    private static int hashCode(int[] arr_v, int v) {
    }

    private static int hashCode(Object[] arr_object, int v) {
    }

    @Override
    public int hashCode() {
    }

    public void makeImmutable() {
    }

    boolean mergeFieldFrom(int v, CodedInputStream codedInputStream0) throws IOException {
    }

    private UnknownFieldSetLite mergeFrom(CodedInputStream codedInputStream0) throws IOException {
    }

    UnknownFieldSetLite mergeLengthDelimitedField(int v, ByteString byteString0) {
    }

    UnknownFieldSetLite mergeVarintField(int v, int v1) {
    }

    static UnknownFieldSetLite mutableCopyOf(UnknownFieldSetLite unknownFieldSetLite0, UnknownFieldSetLite unknownFieldSetLite1) {
    }

    static UnknownFieldSetLite newInstance() {
    }

    final void printWithIndent(StringBuilder stringBuilder0, int v) {
        for(int v1 = 0; v1 < this.count; ++v1) {
            MessageLiteToString.printField(stringBuilder0, v, String.valueOf(WireFormat.getTagFieldNumber(this.tags[v1])), this.objects[v1]);
        }
    }

    void storeField(int v, Object object0) {
    }

    public void writeAsMessageSetTo(CodedOutputStream codedOutputStream0) throws IOException {
    }

    void writeAsMessageSetTo(Writer writer0) throws IOException {
    }

    private static void writeField(int v, Object object0, Writer writer0) throws IOException {
        switch(v & 7) {
            case 0: {
                writer0.writeInt64(v >>> 3, ((Long)object0).longValue());
                return;
            }
            case 1: {
                writer0.writeFixed64(v >>> 3, ((Long)object0).longValue());
                return;
            }
            case 2: {
                writer0.writeBytes(v >>> 3, ((ByteString)object0));
                return;
            }
            case 3: {
                if(writer0.fieldOrder() == FieldOrder.ASCENDING) {
                    writer0.writeStartGroup(v >>> 3);
                    ((UnknownFieldSetLite)object0).writeTo(writer0);
                    writer0.writeEndGroup(v >>> 3);
                    return;
                }
                writer0.writeEndGroup(v >>> 3);
                ((UnknownFieldSetLite)object0).writeTo(writer0);
                writer0.writeStartGroup(v >>> 3);
                return;
            }
            case 5: {
                writer0.writeFixed32(v >>> 3, ((Integer)object0).intValue());
                return;
            }
            default: {
                throw new RuntimeException(InvalidProtocolBufferException.invalidWireType());
            }
        }
    }

    public void writeTo(CodedOutputStream codedOutputStream0) throws IOException {
        for(int v = 0; v < this.count; ++v) {
            int v1 = this.tags[v];
            int v2 = v1 >>> 3;
            switch(v1 & 7) {
                case 0: {
                    codedOutputStream0.writeUInt64(v2, ((Long)this.objects[v]).longValue());
                    break;
                }
                case 1: {
                    codedOutputStream0.writeFixed64(v2, ((Long)this.objects[v]).longValue());
                    break;
                }
                case 2: {
                    codedOutputStream0.writeBytes(v2, ((ByteString)this.objects[v]));
                    break;
                }
                case 3: {
                    codedOutputStream0.writeTag(v2, 3);
                    ((UnknownFieldSetLite)this.objects[v]).writeTo(codedOutputStream0);
                    codedOutputStream0.writeTag(v2, 4);
                    break;
                }
                case 5: {
                    codedOutputStream0.writeFixed32(v2, ((Integer)this.objects[v]).intValue());
                    break;
                }
                default: {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }
    }

    public void writeTo(Writer writer0) throws IOException {
    }
}

