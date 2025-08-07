package com.google.protobuf;

public interface RpcChannel {
    void callMethod(MethodDescriptor arg1, RpcController arg2, Message arg3, Message arg4, RpcCallback arg5);
}

