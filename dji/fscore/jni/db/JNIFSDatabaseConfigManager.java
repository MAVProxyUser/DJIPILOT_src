package dji.fscore.jni.db;

import android.content.Context;
import java.io.File;
import java.io.IOException;

public class JNIFSDatabaseConfigManager {
    static final class LazyHolder {
        private static final JNIFSDatabaseConfigManager INSTANCE;

        static {
            LazyHolder.INSTANCE = new JNIFSDatabaseConfigManager(null);
        }

        static JNIFSDatabaseConfigManager access$100() {
        }
    }

    private static final String BASIC_TFR_DB_NAME_JNI;
    private static final String PRECISE_TFR_DB_NAME_JNI;
    private static final String SPECIAL_WARNING_DB_NAME_JNI;
    private static final String UNLOCK_DB_NAME_JNI;
    private static final String UNLOCK_LICENSE_DB_NAME_JNI;
    private static final String WHITE_LIST_UNLOCK_DB_NAME_JNI;
    private Context mContext;
    private JNIFSBasicDbConfigManager mJNIFSBasicDbConfigManager;
    private JNIFSPreciseDbConfigManager mJNIFSPreciseDbConfigManager;

    private JNIFSDatabaseConfigManager() {
    }

    JNIFSDatabaseConfigManager(dji.fscore.jni.db.JNIFSDatabaseConfigManager.1 jNIFSDatabaseConfigManager$10) {
    }

    private String checkDbFileExistNRetPath(String s) {
        File file0 = this.mContext.getDatabasePath(s);
        if(!file0.exists()) {
            try {
                file0.createNewFile();
                return file0.getPath();
            }
            catch(IOException iOException0) {
                iOException0.printStackTrace();
                return file0.getPath();
            }
        }
        return file0.getPath();
    }

    public String getBasicStaticDbNameJni() {
    }

    public String getBasicStaticDbSignatureNameJni() {
        return this.mJNIFSBasicDbConfigManager.getBasicStaticDbSignatureNameJni();
    }

    public String getBasicTfrDbNameJni() {
        return this.checkDbFileExistNRetPath("flysafe_app_dynamic_areas.db");
    }

    public static JNIFSDatabaseConfigManager getInstance() {
    }

    public String getPreciseStaticDbNameJni() {
    }

    public String getPreciseTfrDbNameJni() {
    }

    public String getSpecialWarningDbNameJni() {
    }

    public String getUnlockDbNameJni() {
    }

    public String getUnlockLicenseDbNameJni() {
    }

    public String getWhiteListUnlockDbNameJni() {
    }

    class dji.fscore.jni.db.JNIFSDatabaseConfigManager.1 {
    }

}

