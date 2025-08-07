package com.mapbox.mapboxsdk.http;

public interface HttpResponder {
    void handleFailure(int arg1, String arg2);

    void onResponse(int arg1, String arg2, String arg3, String arg4, String arg5, String arg6, String arg7, byte[] arg8);
}

