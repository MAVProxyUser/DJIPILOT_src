package dji.fscore.jni;

import dji.fscore.jni.db.JNIFSBasicDbUpgradeHelper.DatabaseErrorJni;

public class JNICommonCallbacks {
    public interface JNICommonCallback {
        void onFailure(int arg1);

        void onSuccess();
    }

    public interface JNICommonCallbackWith {
        void onResult(Object arg1);
    }

    public interface JNIEnumCallback {
        void onFailure(DatabaseErrorJni arg1);

        void onSuccess();
    }

}

