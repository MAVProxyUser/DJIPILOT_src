package com.google.android.exoplayer.upstream;

public interface TransferListener {
    void onBytesTransferred(int arg1);

    void onTransferEnd();

    void onTransferStart();
}

