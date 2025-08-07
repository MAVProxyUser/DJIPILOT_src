package com.google.protobuf;

import java.util.List;
import java.util.Map;

public interface MessageOrBuilder extends MessageLiteOrBuilder {
    List findInitializationErrors();

    Map getAllFields();

    Message getDefaultInstanceForType();

    Descriptor getDescriptorForType();

    Object getField(FieldDescriptor arg1);

    String getInitializationErrorString();

    FieldDescriptor getOneofFieldDescriptor(OneofDescriptor arg1);

    Object getRepeatedField(FieldDescriptor arg1, int arg2);

    int getRepeatedFieldCount(FieldDescriptor arg1);

    UnknownFieldSet getUnknownFields();

    boolean hasField(FieldDescriptor arg1);

    boolean hasOneof(OneofDescriptor arg1);
}

