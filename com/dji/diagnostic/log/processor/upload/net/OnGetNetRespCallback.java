package com.dji.diagnostic.log.processor.upload.net;

public interface OnGetNetRespCallback {
    void onError(String arg1);

    void onSuccess(Object arg1);
}

