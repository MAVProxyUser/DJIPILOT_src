package dji.upgrade.internal.csdk.commonadapter.network;

public class DownloadProgressCallback {
    private long mCppCallbackPtr;

    public DownloadProgressCallback(long v) {
        this.mCppCallbackPtr = v;
    }

    public void onProgress(float f) {
    }
}

