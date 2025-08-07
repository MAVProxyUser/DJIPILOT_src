package com.google.protobuf;

public interface RpcController {
    String errorText();

    boolean failed();

    boolean isCanceled();

    void notifyOnCancel(RpcCallback arg1);

    void reset();

    void setFailed(String arg1);

    void startCancel();
}

