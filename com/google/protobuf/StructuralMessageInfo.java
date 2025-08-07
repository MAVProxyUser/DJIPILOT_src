package com.google.protobuf;

import java.util.ArrayList;
import java.util.List;

final class StructuralMessageInfo implements MessageInfo {
    public static final class Builder {
        private int[] checkInitialized;
        private Object defaultInstance;
        private final List fields;
        private boolean messageSetWireFormat;
        private ProtoSyntax syntax;
        private boolean wasBuilt;

        public Builder() {
            this.checkInitialized = null;
            this.fields = new ArrayList();
        }

        public Builder(int v) {
        }

        public StructuralMessageInfo build() {
        }

        public void withCheckInitialized(int[] arr_v) {
            this.checkInitialized = arr_v;
        }

        public void withDefaultInstance(Object object0) {
        }

        public void withField(FieldInfo fieldInfo0) {
            if(!this.wasBuilt) {
                this.fields.add(fieldInfo0);
                return;
            }
            throw new IllegalStateException("Builder can only build once");
        }

        public void withMessageSetWireFormat(boolean z) {
        }

        public void withSyntax(ProtoSyntax protoSyntax0) {
        }
    }

    private final int[] checkInitialized;
    private final MessageLite defaultInstance;
    private final FieldInfo[] fields;
    private final boolean messageSetWireFormat;
    private final ProtoSyntax syntax;

    StructuralMessageInfo(ProtoSyntax protoSyntax0, boolean z, int[] arr_v, FieldInfo[] arr_fieldInfo, Object object0) {
    }

    public int[] getCheckInitialized() {
        return this.checkInitialized;
    }

    @Override  // com.google.protobuf.MessageInfo
    public MessageLite getDefaultInstance() {
    }

    public FieldInfo[] getFields() {
    }

    @Override  // com.google.protobuf.MessageInfo
    public ProtoSyntax getSyntax() {
    }

    @Override  // com.google.protobuf.MessageInfo
    public boolean isMessageSetWireFormat() {
        return this.messageSetWireFormat;
    }

    public static Builder newBuilder() {
    }

    public static Builder newBuilder(int v) {
    }
}

