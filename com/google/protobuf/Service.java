package com.google.protobuf;

public interface Service {
    void callMethod(MethodDescriptor arg1, RpcController arg2, Message arg3, RpcCallback arg4);

    ServiceDescriptor getDescriptorForType();

    Message getRequestPrototype(MethodDescriptor arg1);

    Message getResponsePrototype(MethodDescriptor arg1);
}

