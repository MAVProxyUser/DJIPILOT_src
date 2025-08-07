package dji.fscore.jni.db;

import dji.fscore.jni.IJNICommonEnum;
import dji.fscore.jni.JNICommonCallbacks.JNICommonCallback;
import dji.fscore.jni.JNICommonCallbacks.JNICommonCallbackWith;
import dji.fscore.jni.JNICommonCallbacks.JNIEnumCallback;
import dji.midware.data.forbid.util.NFZLogUtil;

public class JNIFSBasicDbUpgradeHelper {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DatabaseErrorJni extends Enum implements IJNICommonEnum {
        private static final DatabaseErrorJni[] $VALUES;
        public static final enum DatabaseErrorJni DataBaseErrorStart;
        public static final enum DatabaseErrorJni DataBaseFileError;
        public static final enum DatabaseErrorJni DataBaseFileUnknownError;
        public static final enum DatabaseErrorJni DataBaseInvalidParams;
        public static final enum DatabaseErrorJni DataBaseNotReady;
        public static final enum DatabaseErrorJni OTHER;
        int mValue;
        private static volatile DatabaseErrorJni[] sValues;

        static {
        }

        private DatabaseErrorJni(String s, int v, int v1) {
            super(s, v);
            this.mValue = -1;
            this.mValue = v1;
        }

        @Override  // dji.fscore.jni.IJNICommonEnum
        public int getValue() {
        }

        public static DatabaseErrorJni ofValue(int v) {
            if(DatabaseErrorJni.sValues == null) {
                DatabaseErrorJni.sValues = DatabaseErrorJni.values();
            }
            DatabaseErrorJni[] arr_jNIFSBasicDbUpgradeHelper$DatabaseErrorJni = DatabaseErrorJni.sValues;
            for(int v1 = 0; v1 < arr_jNIFSBasicDbUpgradeHelper$DatabaseErrorJni.length; ++v1) {
                DatabaseErrorJni jNIFSBasicDbUpgradeHelper$DatabaseErrorJni0 = arr_jNIFSBasicDbUpgradeHelper$DatabaseErrorJni[v1];
                if(jNIFSBasicDbUpgradeHelper$DatabaseErrorJni0.mValue == v) {
                    return jNIFSBasicDbUpgradeHelper$DatabaseErrorJni0;
                }
            }
            return DatabaseErrorJni.OTHER;
        }

        public static DatabaseErrorJni valueOf(String s) {
            return (DatabaseErrorJni)Enum.valueOf(DatabaseErrorJni.class, s);
        }

        public static DatabaseErrorJni[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DatabaseStateJni extends Enum implements IJNICommonEnum {
        private static final DatabaseStateJni[] $VALUES;
        public static final enum DatabaseStateJni Error;
        public static final enum DatabaseStateJni Fetching;
        public static final enum DatabaseStateJni InValid;
        public static final enum DatabaseStateJni Init;
        public static final enum DatabaseStateJni Loading;
        public static final enum DatabaseStateJni Ready;
        public static final enum DatabaseStateJni Unknown;
        public static final enum DatabaseStateJni Updating;
        int mValue;
        private static volatile DatabaseStateJni[] sValues;

        static {
        }

        private DatabaseStateJni(String s, int v, int v1) {
        }

        @Override  // dji.fscore.jni.IJNICommonEnum
        public int getValue() {
        }

        public static DatabaseStateJni ofValue(int v) {
            if(DatabaseStateJni.sValues == null) {
                DatabaseStateJni.sValues = DatabaseStateJni.values();
            }
            DatabaseStateJni[] arr_jNIFSBasicDbUpgradeHelper$DatabaseStateJni = DatabaseStateJni.sValues;
            for(int v1 = 0; v1 < arr_jNIFSBasicDbUpgradeHelper$DatabaseStateJni.length; ++v1) {
                DatabaseStateJni jNIFSBasicDbUpgradeHelper$DatabaseStateJni0 = arr_jNIFSBasicDbUpgradeHelper$DatabaseStateJni[v1];
                if(jNIFSBasicDbUpgradeHelper$DatabaseStateJni0.mValue == v) {
                    return jNIFSBasicDbUpgradeHelper$DatabaseStateJni0;
                }
            }
            return DatabaseStateJni.Unknown;
        }

        public static DatabaseStateJni valueOf(String s) {
        }

        public static DatabaseStateJni[] values() {
        }
    }

    static final class LazyHolder {
        private static final JNIFSBasicDbUpgradeHelper INSTANCE;

        static {
        }

        static JNIFSBasicDbUpgradeHelper access$000() {
        }
    }

    public interface OnBasicDbJniListener {
        void onDbVersionChanged(String arg1);
    }

    private static int PackManagerUnknownError;
    private DatabaseStateJni mDatabaseState;
    private String mDbVersion;
    private OnBasicDbJniListener mOnBasicDbJniListener;

    static {
    }

    public JNIFSBasicDbUpgradeHelper() {
        this.mDbVersion = "00.00.00.01";
        this.mDatabaseState = DatabaseStateJni.Unknown;
    }

    static int access$104() {
    }

    public static void getBasicDbVersion(JNICommonCallbackWith jNICommonCallbacks$JNICommonCallbackWith0) {

        final class dji.fscore.jni.db.JNIFSBasicDbUpgradeHelper.1 implements JNICommonCallbackWith {
            final JNICommonCallbackWith val$callbackWith;

            dji.fscore.jni.db.JNIFSBasicDbUpgradeHelper.1(JNICommonCallbackWith jNICommonCallbacks$JNICommonCallbackWith0) {
            }

            @Override  // dji.fscore.jni.JNICommonCallbacks$JNICommonCallbackWith
            public void onResult(Object object0) {
            }

            public void onResult(String s) {
                this.val$callbackWith.onResult(s);
            }
        }

    }

    public DatabaseStateJni getDatabaseState() {
    }

    public String getDbVersion() {
    }

    public static JNIFSBasicDbUpgradeHelper getInstance() {
    }

    private static native void native_checkBaseDatabaseUpgradeState() {
    }

    private static native void native_getBaseDbVersion(JNICommonCallbackWith arg0) {
    }

    private static native void native_replaceOldDatabaseFile(JNICommonCallback arg0) {
    }

    private static native void native_setDownloadZipNewDatabaseFilePath(String arg0) {
    }

    private static native void native_setUnzipNewDatabaseFilePath(String arg0) {
    }

    private static void onBasicDbStateChangeJni(int v) {
    }

    private static void onBasicDbVersionChangeJni(String s) {
        JNIFSBasicDbUpgradeHelper.getInstance().mDbVersion = s;
        if(JNIFSBasicDbUpgradeHelper.getInstance().mOnBasicDbJniListener != null) {
            JNIFSBasicDbUpgradeHelper.getInstance().mOnBasicDbJniListener.onDbVersionChanged(s);
        }
        NFZLogUtil.LOGD(("jni basic db version: " + s));
    }

    private static void onUpgradeStateChangeJni(int v, float f) {
    }

    public static void replaceBasicDatabaseFile(String s, JNIEnumCallback jNICommonCallbacks$JNIEnumCallback0) {

        final class dji.fscore.jni.db.JNIFSBasicDbUpgradeHelper.2 implements JNICommonCallback {
            final JNIEnumCallback val$callback;

            dji.fscore.jni.db.JNIFSBasicDbUpgradeHelper.2(JNIEnumCallback jNICommonCallbacks$JNIEnumCallback0) {
            }

            @Override  // dji.fscore.jni.JNICommonCallbacks$JNICommonCallback
            public void onFailure(int v) {
            }

            @Override  // dji.fscore.jni.JNICommonCallbacks$JNICommonCallback
            public void onSuccess() {
                this.val$callback.onSuccess();
            }
        }

    }

    public void setOnBasicDbJniListener(OnBasicDbJniListener jNIFSBasicDbUpgradeHelper$OnBasicDbJniListener0) {
    }
}

