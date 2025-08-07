package dji.fscore.jni.pack;

public class JNIPackCallbackWrapper implements JNIPackCommonCallback {
    private long mCppCallbackPtr;

    public JNIPackCallbackWrapper(long v) {
    }

    @Override  // dji.fscore.jni.pack.JNIPackCommonCallback
    public void onResult(int v, byte[] arr_b, int v1, int v2) {
        JNIPackHelper.native_PackCallback(this.mCppCallbackPtr, v, arr_b, v1, v2);
    }
}

