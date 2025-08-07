package dji.internal.logics.whitelist.listeners;

import dji.common.DJIFlyForbidError;

public interface FetchEncryptedListFromServerEventListener {
    void O0000000000(byte[] arg1);

    void onFail(DJIFlyForbidError arg1);

    void onProgressChange(int arg1);

    void onStart();
}

