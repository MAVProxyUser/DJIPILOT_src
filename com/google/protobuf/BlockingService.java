package com.google.protobuf;

public interface BlockingService {
    Message callBlockingMethod(MethodDescriptor arg1, RpcController arg2, Message arg3) throws ServiceException;

    ServiceDescriptor getDescriptorForType();

    Message getRequestPrototype(MethodDescriptor arg1);

    Message getResponsePrototype(MethodDescriptor arg1);
}

