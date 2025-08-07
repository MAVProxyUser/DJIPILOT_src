package dji.internal.logics.whitelist.listeners;

import dji.common.DJIFlyForbidError;

public interface SendEncryptedListToAircraftEventListener {
    void onFail(DJIFlyForbidError arg1);

    void onProgressChange(int arg1);

    void onSucceed();
}

