package dji.sdksharedlib.listener;

public class DJISDKCacheListenerAssistant {
    private boolean isRunInMainThread;

    public DJISDKCacheListenerAssistant(boolean z) {
    }

    public boolean getThread() {
        return this.isRunInMainThread;
    }
}

