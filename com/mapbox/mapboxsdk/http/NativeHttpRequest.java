package com.mapbox.mapboxsdk.http;

import com.mapbox.mapboxsdk.Mapbox;
import java.util.concurrent.locks.ReentrantLock;

public class NativeHttpRequest implements HttpResponder {
    private final HttpRequest httpRequest;
    private final ReentrantLock lock;
    private long nativePtr;

    private NativeHttpRequest(long v, String s, String s1, String s2, boolean z) {
        this.httpRequest = Mapbox.getModuleProvider().cpe();
        this.lock = new ReentrantLock();
        this.nativePtr = v;
        if(s.startsWith("local://")) {
            this.executeLocalRequest(s);
            return;
        }
        this.httpRequest.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, v, s, s1, s2, z);
    }

    static ReentrantLock access$000(NativeHttpRequest nativeHttpRequest0) {
    }

    static long access$100(NativeHttpRequest nativeHttpRequest0) {
    }

    static void access$200(NativeHttpRequest nativeHttpRequest0, int v, String s, String s1, String s2, String s3, String s4, String s5, byte[] arr_b) {
    }

    public void cancel() {
    }

    private void executeLocalRequest(String s) {

        class com.mapbox.mapboxsdk.http.NativeHttpRequest.1 implements OnLocalRequestResponse {
            final NativeHttpRequest ibi;

            com.mapbox.mapboxsdk.http.NativeHttpRequest.1(NativeHttpRequest nativeHttpRequest0) {
            }

            @Override  // com.mapbox.mapboxsdk.http.LocalRequestTask$OnLocalRequestResponse
            public void Illllllllllll(byte[] arr_b) {
            }
        }

    }

    @Override  // com.mapbox.mapboxsdk.http.HttpResponder
    public void handleFailure(int v, String s) {
    }

    private native void nativeOnFailure(int arg1, String arg2) {
    }

    private native void nativeOnResponse(int arg1, String arg2, String arg3, String arg4, String arg5, String arg6, String arg7, byte[] arg8) {
    }

    @Override  // com.mapbox.mapboxsdk.http.HttpResponder
    public void onResponse(int v, String s, String s1, String s2, String s3, String s4, String s5, byte[] arr_b) {
    }
}

