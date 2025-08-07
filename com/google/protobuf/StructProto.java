package com.google.protobuf;

public final class StructProto {
    private static FileDescriptor descriptor;
    static final Descriptor internal_static_google_protobuf_ListValue_descriptor;
    static final FieldAccessorTable internal_static_google_protobuf_ListValue_fieldAccessorTable;
    static final Descriptor internal_static_google_protobuf_Struct_FieldsEntry_descriptor;
    static final FieldAccessorTable internal_static_google_protobuf_Struct_FieldsEntry_fieldAccessorTable;
    static final Descriptor internal_static_google_protobuf_Struct_descriptor;
    static final FieldAccessorTable internal_static_google_protobuf_Struct_fieldAccessorTable;
    static final Descriptor internal_static_google_protobuf_Value_descriptor;
    static final FieldAccessorTable internal_static_google_protobuf_Value_fieldAccessorTable;

    static {
        StructProto.descriptor = FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u001Cgoogle/protobuf/struct.proto\u0012\u000Fgoogle.protobuf\"\u0084\u0001\n\u0006Struct\u00123\n\u0006fields\u0018\u0001 \u0003(\u000B2#.google.protobuf.Struct.FieldsEntry\u001AE\n\u000BFieldsEntry\u0012\u000B\n\u0003key\u0018\u0001 \u0001(\t\u0012%\n\u0005value\u0018\u0002 \u0001(\u000B2\u0016.google.protobuf.Value:\u00028\u0001\"\u00EA\u0001\n\u0005Value\u00120\n\nnull_value\u0018\u0001 \u0001(\u000E2\u001A.google.protobuf.NullValueH\u0000\u0012\u0016\n\fnumber_value\u0018\u0002 \u0001(\u0001H\u0000\u0012\u0016\n\fstring_value\u0018\u0003 \u0001(\tH\u0000\u0012\u0014\n\nbool_value\u0018\u0004 \u0001(\bH\u0000\u0012/\n\fstruct_value\u0018\u0005 \u0001(\u000B2\u0017.google.protobuf.StructH\u0000\u00120\n\nlist_value\u0018\u0006 \u0001(\u000B2\u001A.google.protobuf.ListValueH\u0000B\u0006\n\u0004kind\"3\n\tListValue\u0012&\n\u0006values\u0018\u0001 \u0003(\u000B2\u0016.google.protobuf.Value*\u001B\n\tNullValue\u0012\u000E\n\nNULL_VALUE\u0010\u0000B\u0081\u0001\n\u0013com.google.protobufB\u000BStructProtoP\u0001Z1github.com/golang/protobuf/ptypes/struct;structpb\u00F8\u0001\u0001\u00A2\u0002\u0003GPB\u00AA\u0002\u001EGoogle.Protobuf.WellKnownTypesb\u0006proto3"}, new FileDescriptor[0]);
        StructProto.internal_static_google_protobuf_Struct_descriptor = (Descriptor)StructProto.getDescriptor().getMessageTypes().get(0);
        StructProto.internal_static_google_protobuf_Struct_fieldAccessorTable = new FieldAccessorTable(StructProto.internal_static_google_protobuf_Struct_descriptor, new String[]{"Fields"});
        StructProto.internal_static_google_protobuf_Struct_FieldsEntry_descriptor = (Descriptor)StructProto.internal_static_google_protobuf_Struct_descriptor.getNestedTypes().get(0);
        StructProto.internal_static_google_protobuf_Struct_FieldsEntry_fieldAccessorTable = new FieldAccessorTable(StructProto.internal_static_google_protobuf_Struct_FieldsEntry_descriptor, new String[]{"Key", "Value"});
        StructProto.internal_static_google_protobuf_Value_descriptor = (Descriptor)StructProto.getDescriptor().getMessageTypes().get(1);
        StructProto.internal_static_google_protobuf_Value_fieldAccessorTable = new FieldAccessorTable(StructProto.internal_static_google_protobuf_Value_descriptor, new String[]{"NullValue", "NumberValue", "StringValue", "BoolValue", "StructValue", "ListValue", "Kind"});
        StructProto.internal_static_google_protobuf_ListValue_descriptor = (Descriptor)StructProto.getDescriptor().getMessageTypes().get(2);
        StructProto.internal_static_google_protobuf_ListValue_fieldAccessorTable = new FieldAccessorTable(StructProto.internal_static_google_protobuf_ListValue_descriptor, new String[]{"Values"});
    }

    public static FileDescriptor getDescriptor() {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry0) {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite0) {
    }
}

