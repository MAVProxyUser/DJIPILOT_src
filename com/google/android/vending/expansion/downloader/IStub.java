package com.google.android.vending.expansion.downloader;

import android.content.Context;
import android.os.Messenger;

public interface IStub {
    void connect(Context arg1);

    void disconnect(Context arg1);

    Messenger getMessenger();
}

