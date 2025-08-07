package com.mapbox.mapboxsdk.location;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;

class StaleStateManager {
    static class StaleMessageHandler extends Handler {
        private final WeakReference ifF;

        private StaleMessageHandler(StaleStateManager staleStateManager0) {
        }

        StaleMessageHandler(StaleStateManager staleStateManager0, com.mapbox.mapboxsdk.location.StaleStateManager.1 staleStateManager$10) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    private long delayTime;
    private final OnLocationStaleListener ifC;
    private final StaleMessageHandler ifD;
    private final int ifE;
    private boolean ifd;
    private boolean isEnabled;

    StaleStateManager(OnLocationStaleListener onLocationStaleListener0, LocationComponentOptions locationComponentOptions0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StaleStateManager staleStateManager0, boolean z) {
    }

    void Zzzzzzzz(long v) {
    }

    void ctb() {
    }

    private void ctc() {
    }

    boolean isStale() {
    }

    private void nx(boolean z) {
    }

    void onStart() {
        if(!this.ifd) {
            this.ctc();
        }
    }

    void onStop() {
    }

    void setEnabled(boolean z) {
        if(z) {
            this.nx(this.ifd);
        }
        else if(this.isEnabled) {
            this.onStop();
            this.ifC.no(false);
        }
        this.isEnabled = z;
    }

    class com.mapbox.mapboxsdk.location.StaleStateManager.1 {
    }

}

