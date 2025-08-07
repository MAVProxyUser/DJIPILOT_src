package com.amazonaws.mobileconnectors.s3.transferutility;

public interface TransferListener {
    void onError(int arg1, Exception arg2);

    void onProgressChanged(int arg1, long arg2, long arg3);

    void onStateChanged(int arg1, TransferState arg2);
}

