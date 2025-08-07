package com.google.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;

final class FieldSet {
    public interface FieldDescriptorLite extends Comparable {
        EnumLiteMap getEnumType();

        JavaType getLiteJavaType();

        FieldType getLiteType();

        int getNumber();

        Builder internalMergeFrom(Builder arg1, MessageLite arg2);

        boolean isPacked();

        boolean isRepeated();
    }

    private static final FieldSet DEFAULT_INSTANCE;
    private final SmallSortedMap fields;
    private boolean hasLazyField;
    private boolean isImmutable;

    static {
    }

    private FieldSet() {
    }

    private FieldSet(boolean z) {
        this.hasLazyField = false;
        this.fields = SmallSortedMap.newFieldMap(0);
        this.makeImmutable();
    }

    public void addRepeatedField(FieldDescriptorLite fieldSet$FieldDescriptorLite0, Object object0) {
    }

    public void clear() {
    }

    public void clearField(FieldDescriptorLite fieldSet$FieldDescriptorLite0) {
    }

    public FieldSet clone() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    private void cloneFieldEntry(Map map0, Map.Entry map$Entry0) {
    }

    private Object cloneIfMutable(Object object0) {
        if((object0 instanceof byte[])) {
            byte[] arr_b = new byte[((byte[])object0).length];
            System.arraycopy(((byte[])object0), 0, arr_b, 0, ((byte[])object0).length);
            return arr_b;
        }
        return object0;
    }

    static int computeElementSize(FieldType wireFormat$FieldType0, int v, Object object0) {
        return (wireFormat$FieldType0 == FieldType.GROUP ? CodedOutputStream.computeTagSize(v) * 2 : CodedOutputStream.computeTagSize(v)) + FieldSet.computeElementSizeNoTag(wireFormat$FieldType0, object0);
    }

    static int computeElementSizeNoTag(FieldType wireFormat$FieldType0, Object object0) {
    }

    public static int computeFieldSize(FieldDescriptorLite fieldSet$FieldDescriptorLite0, Object object0) {
    }

    Iterator descendingIterator() {
    }

    public static FieldSet emptySet() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Map getAllFields() {
    }

    public Object getField(FieldDescriptorLite fieldSet$FieldDescriptorLite0) {
    }

    private int getMessageSetSerializedSize(Map.Entry map$Entry0) {
    }

    public int getMessageSetSerializedSize() {
        int v1 = 0;
        for(int v = 0; v < this.fields.getNumArrayEntries(); ++v) {
            v1 += this.getMessageSetSerializedSize(this.fields.getArrayEntryAt(v));
        }
        for(Object object0: this.fields.getOverflowEntries()) {
            v1 += this.getMessageSetSerializedSize(((Map.Entry)object0));
        }
        return v1;
    }

    public Object getRepeatedField(FieldDescriptorLite fieldSet$FieldDescriptorLite0, int v) {
        if(fieldSet$FieldDescriptorLite0.isRepeated()) {
            Object object0 = this.getField(fieldSet$FieldDescriptorLite0);
            if(object0 != null) {
                return ((List)object0).get(v);
            }
            throw new IndexOutOfBoundsException();
        }
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    public int getRepeatedFieldCount(FieldDescriptorLite fieldSet$FieldDescriptorLite0) {
    }

    public int getSerializedSize() {
    }

    static int getWireFormatForFieldType(FieldType wireFormat$FieldType0, boolean z) {
    }

    public boolean hasField(FieldDescriptorLite fieldSet$FieldDescriptorLite0) {
    }

    @Override
    public int hashCode() {
    }

    boolean isEmpty() {
        return this.fields.isEmpty();
    }

    public boolean isImmutable() {
    }

    private boolean isInitialized(Map.Entry map$Entry0) {
    }

    public boolean isInitialized() {
    }

    public Iterator iterator() {
        return this.hasLazyField ? new LazyIterator(this.fields.entrySet().iterator()) : this.fields.entrySet().iterator();
    }

    public void makeImmutable() {
    }

    public void mergeFrom(FieldSet fieldSet0) {
    }

    private void mergeFromField(Map.Entry map$Entry0) {
        FieldDescriptorLite fieldSet$FieldDescriptorLite0 = (FieldDescriptorLite)map$Entry0.getKey();
        Object object0 = map$Entry0.getValue();
        if((object0 instanceof LazyField)) {
            object0 = ((LazyField)object0).getValue();
        }
        if(fieldSet$FieldDescriptorLite0.isRepeated()) {
            Object object1 = this.getField(fieldSet$FieldDescriptorLite0);
            if(object1 == null) {
                object1 = new ArrayList();
            }
            for(Object object2: ((List)object0)) {
                ((List)object1).add(this.cloneIfMutable(object2));
            }
            this.fields.put(fieldSet$FieldDescriptorLite0, object1);
            return;
        }
        if(fieldSet$FieldDescriptorLite0.getLiteJavaType() == JavaType.MESSAGE) {
            Object object3 = this.getField(fieldSet$FieldDescriptorLite0);
            if(object3 == null) {
                Object object4 = this.cloneIfMutable(object0);
                this.fields.put(fieldSet$FieldDescriptorLite0, object4);
                return;
            }
            MessageLite messageLite0 = fieldSet$FieldDescriptorLite0.internalMergeFrom(((MessageLite)object3).toBuilder(), ((MessageLite)object0)).build();
            this.fields.put(fieldSet$FieldDescriptorLite0, messageLite0);
            return;
        }
        Object object5 = this.cloneIfMutable(object0);
        this.fields.put(fieldSet$FieldDescriptorLite0, object5);
    }

    public static FieldSet newFieldSet() {
    }

    public static Object readPrimitiveField(CodedInputStream codedInputStream0, FieldType wireFormat$FieldType0, boolean z) throws IOException {
    }

    public void setField(FieldDescriptorLite fieldSet$FieldDescriptorLite0, Object object0) {
    }

    public void setRepeatedField(FieldDescriptorLite fieldSet$FieldDescriptorLite0, int v, Object object0) {
    }

    private static void verifyType(FieldType wireFormat$FieldType0, Object object0) {
        Internal.checkNotNull(object0);
        boolean z = false;
        switch(com.google.protobuf.FieldSet.1.$SwitchMap$com$google$protobuf$WireFormat$JavaType[wireFormat$FieldType0.getJavaType().ordinal()]) {
            case 1: {
                z = object0 instanceof Integer;
                break;
            }
            case 2: {
                z = object0 instanceof Long;
                break;
            }
            case 3: {
                z = object0 instanceof Float;
                break;
            }
            case 4: {
                z = object0 instanceof Double;
                break;
            }
            case 5: {
                z = object0 instanceof Boolean;
                break;
            }
            case 6: {
                z = object0 instanceof String;
                break;
            }
            case 7: {
                if(((object0 instanceof ByteString)) || ((object0 instanceof byte[]))) {
                    z = true;
                }
                break;
            }
            case 8: {
                if(((object0 instanceof Integer)) || ((object0 instanceof EnumLite))) {
                    z = true;
                }
                break;
            }
            case 9: {
                if(((object0 instanceof MessageLite)) || ((object0 instanceof LazyField))) {
                    z = true;
                }
            }
        }
        if(z) {
            return;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    static void writeElement(CodedOutputStream codedOutputStream0, FieldType wireFormat$FieldType0, int v, Object object0) throws IOException {
    }

    static void writeElementNoTag(CodedOutputStream codedOutputStream0, FieldType wireFormat$FieldType0, Object object0) throws IOException {
    }

    public static void writeField(FieldDescriptorLite fieldSet$FieldDescriptorLite0, Object object0, CodedOutputStream codedOutputStream0) throws IOException {
        FieldType wireFormat$FieldType0 = fieldSet$FieldDescriptorLite0.getLiteType();
        int v = fieldSet$FieldDescriptorLite0.getNumber();
        if(!fieldSet$FieldDescriptorLite0.isRepeated()) {
            if((object0 instanceof LazyField)) {
                FieldSet.writeElement(codedOutputStream0, wireFormat$FieldType0, v, ((LazyField)object0).getValue());
                return;
            }
            FieldSet.writeElement(codedOutputStream0, wireFormat$FieldType0, v, object0);
        }
        else if(fieldSet$FieldDescriptorLite0.isPacked()) {
            codedOutputStream0.writeTag(v, 2);
            int v1 = 0;
            for(Object object1: ((List)object0)) {
                v1 += FieldSet.computeElementSizeNoTag(wireFormat$FieldType0, object1);
            }
            codedOutputStream0.writeRawVarint32(v1);
            for(Object object2: ((List)object0)) {
                FieldSet.writeElementNoTag(codedOutputStream0, wireFormat$FieldType0, object2);
            }
        }
        else {
            for(Object object3: ((List)object0)) {
                FieldSet.writeElement(codedOutputStream0, wireFormat$FieldType0, v, object3);
            }
        }
    }

    private void writeMessageSetTo(Map.Entry map$Entry0, CodedOutputStream codedOutputStream0) throws IOException {
        FieldDescriptorLite fieldSet$FieldDescriptorLite0 = (FieldDescriptorLite)map$Entry0.getKey();
        if(fieldSet$FieldDescriptorLite0.getLiteJavaType() == JavaType.MESSAGE && !fieldSet$FieldDescriptorLite0.isRepeated() && !fieldSet$FieldDescriptorLite0.isPacked()) {
            Object object0 = map$Entry0.getValue();
            if((object0 instanceof LazyField)) {
                object0 = ((LazyField)object0).getValue();
            }
            codedOutputStream0.writeMessageSetExtension(((FieldDescriptorLite)map$Entry0.getKey()).getNumber(), ((MessageLite)object0));
            return;
        }
        FieldSet.writeField(fieldSet$FieldDescriptorLite0, map$Entry0.getValue(), codedOutputStream0);
    }

    public void writeMessageSetTo(CodedOutputStream codedOutputStream0) throws IOException {
    }

    public void writeTo(CodedOutputStream codedOutputStream0) throws IOException {
        for(int v = 0; v < this.fields.getNumArrayEntries(); ++v) {
            Map.Entry map$Entry0 = this.fields.getArrayEntryAt(v);
            FieldSet.writeField(((FieldDescriptorLite)map$Entry0.getKey()), map$Entry0.getValue(), codedOutputStream0);
        }
        for(Object object0: this.fields.getOverflowEntries()) {
            FieldSet.writeField(((FieldDescriptorLite)((Map.Entry)object0).getKey()), ((Map.Entry)object0).getValue(), codedOutputStream0);
        }
    }

    class com.google.protobuf.FieldSet.1 {
        static final int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;
        static final int[] $SwitchMap$com$google$protobuf$WireFormat$JavaType;

        static {
        }
    }

}

