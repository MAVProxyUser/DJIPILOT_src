package com.facebook.stetho.websocket;

import java.io.IOException;

interface WriteCallback {
    void onFailure(IOException arg1);

    void onSuccess();
}

