package com.facebook.stetho.inspector.network;

import java.io.IOException;

public interface ResponseHandler {
    void onEOF();

    void onError(IOException arg1);

    void onRead(int arg1);

    void onReadDecoded(int arg1);
}

