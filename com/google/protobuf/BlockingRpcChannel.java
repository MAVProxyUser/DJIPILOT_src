package com.google.protobuf;

public interface BlockingRpcChannel {
    Message callBlockingMethod(MethodDescriptor arg1, RpcController arg2, Message arg3, Message arg4) throws ServiceException;
}

