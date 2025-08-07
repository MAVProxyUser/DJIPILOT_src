package dji.waypointv2.natives.pack;

public class JNIPackCallbackWrapper implements JNIPackCommonCallback {
    private long mCppCallbackPtr;

    public JNIPackCallbackWrapper(long v) {
        this.mCppCallbackPtr = v;
    }

    @Override  // dji.waypointv2.natives.pack.JNIPackCommonCallback
    public void onResult(int v, PackRoute packHelper$PackRoute0, PackRoute packHelper$PackRoute1, byte[] arr_b, int v1, int v2) {
    }
}

