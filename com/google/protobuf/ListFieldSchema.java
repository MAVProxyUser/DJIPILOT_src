package com.google.protobuf;

import java.util.Collections;
import java.util.List;

abstract class ListFieldSchema {
    static final class ListFieldSchemaFull extends ListFieldSchema {
        private static final Class UNMODIFIABLE_LIST_CLASS;

        static {
            ListFieldSchemaFull.UNMODIFIABLE_LIST_CLASS = Collections.unmodifiableList(Collections.emptyList()).getClass();
        }

        private ListFieldSchemaFull() {
            super(null);
        }

        ListFieldSchemaFull(com.google.protobuf.ListFieldSchema.1 listFieldSchema$10) {
        }

        static List getList(Object object0, long v) {
            return (List)UnsafeUtil.getObject(object0, v);
        }

        @Override  // com.google.protobuf.ListFieldSchema
        void makeImmutableListAt(Object object0, long v) {
        }

        @Override  // com.google.protobuf.ListFieldSchema
        void mergeListsAt(Object object0, Object object1, long v) {
        }

        private static List mutableListAt(Object object0, long v, int v1) {
        }

        @Override  // com.google.protobuf.ListFieldSchema
        List mutableListAt(Object object0, long v) {
        }
    }

    static final class ListFieldSchemaLite extends ListFieldSchema {
        private ListFieldSchemaLite() {
        }

        ListFieldSchemaLite(com.google.protobuf.ListFieldSchema.1 listFieldSchema$10) {
        }

        static ProtobufList getProtobufList(Object object0, long v) {
        }

        @Override  // com.google.protobuf.ListFieldSchema
        void makeImmutableListAt(Object object0, long v) {
            ListFieldSchemaLite.getProtobufList(object0, v).makeImmutable();
        }

        @Override  // com.google.protobuf.ListFieldSchema
        void mergeListsAt(Object object0, Object object1, long v) {
            ProtobufList internal$ProtobufList0 = ListFieldSchemaLite.getProtobufList(object0, v);
            ProtobufList internal$ProtobufList1 = ListFieldSchemaLite.getProtobufList(object1, v);
            int v1 = internal$ProtobufList0.size();
            int v2 = internal$ProtobufList1.size();
            if(v1 > 0 && v2 > 0) {
                if(!internal$ProtobufList0.isModifiable()) {
                    internal$ProtobufList0 = internal$ProtobufList0.mutableCopyWithCapacity(v2 + v1);
                }
                internal$ProtobufList0.addAll(internal$ProtobufList1);
            }
            if(v1 > 0) {
                internal$ProtobufList1 = internal$ProtobufList0;
            }
            UnsafeUtil.putObject(object0, v, internal$ProtobufList1);
        }

        @Override  // com.google.protobuf.ListFieldSchema
        List mutableListAt(Object object0, long v) {
        }
    }

    private static final ListFieldSchema FULL_INSTANCE;
    private static final ListFieldSchema LITE_INSTANCE;

    static {
    }

    private ListFieldSchema() {
    }

    ListFieldSchema(com.google.protobuf.ListFieldSchema.1 listFieldSchema$10) {
    }

    static ListFieldSchema full() {
        return ListFieldSchema.FULL_INSTANCE;
    }

    static ListFieldSchema lite() {
    }

    abstract void makeImmutableListAt(Object arg1, long arg2);

    abstract void mergeListsAt(Object arg1, Object arg2, long arg3);

    abstract List mutableListAt(Object arg1, long arg2);

    class com.google.protobuf.ListFieldSchema.1 {
    }

}

