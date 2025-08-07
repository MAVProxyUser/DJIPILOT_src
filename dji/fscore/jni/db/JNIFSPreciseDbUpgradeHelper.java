package dji.fscore.jni.db;

import dji.fscore.jni.JNICommonCallbacks.JNICommonCallback;
import dji.fscore.jni.JNICommonCallbacks.JNICommonCallbackWith;
import dji.fscore.jni.JNICommonCallbacks.JNIEnumCallback;
import dji.midware.data.forbid.util.NFZLogUtil;

public class JNIFSPreciseDbUpgradeHelper {
    static final class LazyHolder {
        private static final JNIFSPreciseDbUpgradeHelper INSTANCE;

        static {
            LazyHolder.INSTANCE = new JNIFSPreciseDbUpgradeHelper();
        }

        static JNIFSPreciseDbUpgradeHelper access$000() {
            return LazyHolder.INSTANCE;
        }
    }

    public interface OnPreciseDbJniListener {
        void onDbVersionChanged(String arg1);
    }

    public static final String DEFAULT_VERSION_APP_POLYGON_DB;
    private String mDbVersion;
    private OnPreciseDbJniListener mOnPreciseDbJniListener;

    // String Decryptor: 2 succeeded, 0 failed
    public String getDbVersion() {
        return this.mDbVersion;
    }

    public static JNIFSPreciseDbUpgradeHelper getInstance() {
        return LazyHolder.access$000();
    }

    public static native void native_getPreciseDbVersion(JNICommonCallbackWith arg0) {
    }

    private static native void native_replacePreciseDatabaseFile(String arg0, JNICommonCallback arg1) {
    }

    private static void onPreciseDBVersionChangedJni(String s) {
        JNIFSPreciseDbUpgradeHelper.getInstance().mDbVersion = s;
        if(JNIFSPreciseDbUpgradeHelper.getInstance().mOnPreciseDbJniListener != null) {
            JNIFSPreciseDbUpgradeHelper.getInstance().mOnPreciseDbJniListener.onDbVersionChanged(s);
        }
        NFZLogUtil.LOGD(("jni precise db version: " + s));
    }

    public static void replacePreciseDatabaseFile(String s, JNIEnumCallback jNICommonCallbacks$JNIEnumCallback0) {

        final class dji.fscore.jni.db.JNIFSPreciseDbUpgradeHelper.1 implements JNICommonCallback {
            final JNIEnumCallback val$callback;

            dji.fscore.jni.db.JNIFSPreciseDbUpgradeHelper.1(JNIEnumCallback jNICommonCallbacks$JNIEnumCallback0) {
            }

            @Override  // dji.fscore.jni.JNICommonCallbacks$JNICommonCallback
            public void onFailure(int v) {
                JNIEnumCallback jNICommonCallbacks$JNIEnumCallback0 = this.val$callback;
                if(jNICommonCallbacks$JNIEnumCallback0 != null) {
                    jNICommonCallbacks$JNIEnumCallback0.onFailure(DatabaseErrorJni.ofValue(v));
                }
            }

            @Override  // dji.fscore.jni.JNICommonCallbacks$JNICommonCallback
            public void onSuccess() {
            }
        }

    }

    public void setOnPreciseDbJniListener(OnPreciseDbJniListener jNIFSPreciseDbUpgradeHelper$OnPreciseDbJniListener0) {
        this.mOnPreciseDbJniListener = jNIFSPreciseDbUpgradeHelper$OnPreciseDbJniListener0;
    }
}

