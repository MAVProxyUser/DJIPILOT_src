package com.google.protobuf;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

final class CodedOutputStreamWriter implements Writer {
    private final CodedOutputStream output;

    private CodedOutputStreamWriter(CodedOutputStream codedOutputStream0) {
    }

    @Override  // com.google.protobuf.Writer
    public FieldOrder fieldOrder() {
        return FieldOrder.ASCENDING;
    }

    public static CodedOutputStreamWriter forCodedOutput(CodedOutputStream codedOutputStream0) {
        return codedOutputStream0.wrapper == null ? new CodedOutputStreamWriter(codedOutputStream0) : codedOutputStream0.wrapper;
    }

    public int getTotalBytesWritten() {
    }

    @Override  // com.google.protobuf.Writer
    public void writeBool(int v, boolean z) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeBoolList(int v, List list0, boolean z) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeBytes(int v, ByteString byteString0) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeBytesList(int v, List list0) throws IOException {
        for(int v1 = 0; v1 < list0.size(); ++v1) {
            ByteString byteString0 = (ByteString)list0.get(v1);
            this.output.writeBytes(v, byteString0);
        }
    }

    private void writeDeterministicBooleanMapEntry(int v, boolean z, Object object0, Metadata mapEntryLite$Metadata0) throws IOException {
    }

    private void writeDeterministicIntegerMap(int v, Metadata mapEntryLite$Metadata0, Map map0) throws IOException {
    }

    private void writeDeterministicLongMap(int v, Metadata mapEntryLite$Metadata0, Map map0) throws IOException {
    }

    private void writeDeterministicMap(int v, Metadata mapEntryLite$Metadata0, Map map0) throws IOException {
        switch(com.google.protobuf.CodedOutputStreamWriter.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[mapEntryLite$Metadata0.keyType.ordinal()]) {
            case 1: {
                Object object0 = map0.get(Boolean.FALSE);
                if(object0 != null) {
                    this.writeDeterministicBooleanMapEntry(v, false, object0, mapEntryLite$Metadata0);
                }
                Object object1 = map0.get(Boolean.TRUE);
                if(object1 != null) {
                    this.writeDeterministicBooleanMapEntry(v, true, object1, mapEntryLite$Metadata0);
                }
                return;
            }
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 6: {
                this.writeDeterministicIntegerMap(v, mapEntryLite$Metadata0, map0);
                return;
            }
            case 7: 
            case 8: 
            case 9: 
            case 10: 
            case 11: {
                this.writeDeterministicLongMap(v, mapEntryLite$Metadata0, map0);
                return;
            }
            case 12: {
                this.writeDeterministicStringMap(v, mapEntryLite$Metadata0, map0);
                return;
            }
            default: {
                throw new IllegalArgumentException("does not support key type: " + mapEntryLite$Metadata0.keyType);
            }
        }
    }

    private void writeDeterministicStringMap(int v, Metadata mapEntryLite$Metadata0, Map map0) throws IOException {
        String[] arr_s = new String[map0.size()];
        Iterator iterator0 = map0.keySet().iterator();
        for(int v2 = 0; iterator0.hasNext(); ++v2) {
            Object object0 = iterator0.next();
            arr_s[v2] = (String)object0;
        }
        Arrays.sort(arr_s);
        for(int v1 = 0; v1 < arr_s.length; ++v1) {
            String s = arr_s[v1];
            Object object1 = map0.get(s);
            this.output.writeTag(v, 2);
            int v3 = MapEntryLite.computeSerializedSize(mapEntryLite$Metadata0, s, object1);
            this.output.writeUInt32NoTag(v3);
            MapEntryLite.writeTo(this.output, mapEntryLite$Metadata0, s, object1);
        }
    }

    @Override  // com.google.protobuf.Writer
    public void writeDouble(int v, double f) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeDoubleList(int v, List list0, boolean z) throws IOException {
        int v1 = 0;
        if(z) {
            this.output.writeTag(v, 2);
            int v3 = 0;
            for(int v2 = 0; v2 < list0.size(); ++v2) {
                v3 += CodedOutputStream.computeDoubleSizeNoTag(((Double)list0.get(v2)).doubleValue());
            }
            this.output.writeUInt32NoTag(v3);
            while(v1 < list0.size()) {
                double f = (double)(((Double)list0.get(v1)));
                this.output.writeDoubleNoTag(f);
                ++v1;
            }
        }
        else {
            while(v1 < list0.size()) {
                double f1 = (double)(((Double)list0.get(v1)));
                this.output.writeDouble(v, f1);
                ++v1;
            }
        }
    }

    @Override  // com.google.protobuf.Writer
    public void writeEndGroup(int v) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeEnum(int v, int v1) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeEnumList(int v, List list0, boolean z) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeFixed32(int v, int v1) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeFixed32List(int v, List list0, boolean z) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeFixed64(int v, long v1) throws IOException {
        this.output.writeFixed64(v, v1);
    }

    @Override  // com.google.protobuf.Writer
    public void writeFixed64List(int v, List list0, boolean z) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeFloat(int v, float f) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeFloatList(int v, List list0, boolean z) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeGroup(int v, Object object0) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeGroup(int v, Object object0, Schema schema0) throws IOException {
        this.output.writeGroup(v, ((MessageLite)object0), schema0);
    }

    @Override  // com.google.protobuf.Writer
    public void writeGroupList(int v, List list0) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeGroupList(int v, List list0, Schema schema0) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeInt32(int v, int v1) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeInt32List(int v, List list0, boolean z) throws IOException {
        int v1 = 0;
        if(z) {
            this.output.writeTag(v, 2);
            int v3 = 0;
            for(int v2 = 0; v2 < list0.size(); ++v2) {
                v3 += CodedOutputStream.computeInt32SizeNoTag(((Integer)list0.get(v2)).intValue());
            }
            this.output.writeUInt32NoTag(v3);
            while(v1 < list0.size()) {
                int v4 = (int)(((Integer)list0.get(v1)));
                this.output.writeInt32NoTag(v4);
                ++v1;
            }
        }
        else {
            while(v1 < list0.size()) {
                int v5 = (int)(((Integer)list0.get(v1)));
                this.output.writeInt32(v, v5);
                ++v1;
            }
        }
    }

    @Override  // com.google.protobuf.Writer
    public void writeInt64(int v, long v1) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeInt64List(int v, List list0, boolean z) throws IOException {
    }

    private void writeLazyString(int v, Object object0) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeMap(int v, Metadata mapEntryLite$Metadata0, Map map0) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeMessage(int v, Object object0) throws IOException {
        this.output.writeMessage(v, ((MessageLite)object0));
    }

    @Override  // com.google.protobuf.Writer
    public void writeMessage(int v, Object object0, Schema schema0) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeMessageList(int v, List list0) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeMessageList(int v, List list0, Schema schema0) throws IOException {
        for(int v1 = 0; v1 < list0.size(); ++v1) {
            this.writeMessage(v, list0.get(v1), schema0);
        }
    }

    @Override  // com.google.protobuf.Writer
    public final void writeMessageSetItem(int v, Object object0) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeSFixed32(int v, int v1) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeSFixed32List(int v, List list0, boolean z) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeSFixed64(int v, long v1) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeSFixed64List(int v, List list0, boolean z) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeSInt32(int v, int v1) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeSInt32List(int v, List list0, boolean z) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeSInt64(int v, long v1) throws IOException {
        this.output.writeSInt64(v, v1);
    }

    @Override  // com.google.protobuf.Writer
    public void writeSInt64List(int v, List list0, boolean z) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeStartGroup(int v) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeString(int v, String s) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeStringList(int v, List list0) throws IOException {
        int v1 = 0;
        if((list0 instanceof LazyStringList)) {
            while(v1 < list0.size()) {
                this.writeLazyString(v, ((LazyStringList)list0).getRaw(v1));
                ++v1;
            }
        }
        else {
            while(v1 < list0.size()) {
                String s = (String)list0.get(v1);
                this.output.writeString(v, s);
                ++v1;
            }
        }
    }

    @Override  // com.google.protobuf.Writer
    public void writeUInt32(int v, int v1) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeUInt32List(int v, List list0, boolean z) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeUInt64(int v, long v1) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public void writeUInt64List(int v, List list0, boolean z) throws IOException {
    }

    class com.google.protobuf.CodedOutputStreamWriter.1 {
        static final int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
            com.google.protobuf.CodedOutputStreamWriter.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType = new int[FieldType.values().length];
            try {
                com.google.protobuf.CodedOutputStreamWriter.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.BOOL.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.CodedOutputStreamWriter.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.FIXED32.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.CodedOutputStreamWriter.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.INT32.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.CodedOutputStreamWriter.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.SFIXED32.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.CodedOutputStreamWriter.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.SINT32.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.CodedOutputStreamWriter.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.UINT32.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.CodedOutputStreamWriter.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.FIXED64.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.CodedOutputStreamWriter.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.INT64.ordinal()] = 8;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.CodedOutputStreamWriter.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.SFIXED64.ordinal()] = 9;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.CodedOutputStreamWriter.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.SINT64.ordinal()] = 10;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.CodedOutputStreamWriter.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.UINT64.ordinal()] = 11;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.CodedOutputStreamWriter.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.STRING.ordinal()] = 12;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

