package com.google.protobuf;

public interface ProtocolMessageEnum extends EnumLite {
    EnumDescriptor getDescriptorForType();

    @Override  // com.google.protobuf.Internal$EnumLite
    int getNumber();

    EnumValueDescriptor getValueDescriptor();
}

