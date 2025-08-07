package dji.fscore.jni.db;

import android.content.Context;
import android.util.Log;
import dji.log.DJILog;
import dji.midware.data.forbid.util.FlyforbidUtils;
import dji.midware.data.forbid.util.NFZLogUtil;
import dji.midware.util.ContextUtil;
import dji.midware.util.DjiSharedPreferencesManager;
import dji.pilot.flyunlimit.util.FlyfrbHttpHelper;
import dji.thirdparty.sanselan.util.IOUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class JNIFSBasicDbConfigManager {
    private static final String BASIC_STATIC_DB_NAME_JNI;
    private static final String BASIC_STATIC_DB_SIGNATURE_NAME_JNI;
    private static final String KEY_BASIC_DB_VERSION_FOR_APP_JNI;
    private static final int VERSION_BASIC_DB_FOR_APP_JNI;
    private Context mContext;

    JNIFSBasicDbConfigManager() {
        this.mContext = ContextUtil.getContext();
        File file0 = this.mContext.getDatabasePath("dji.nfzdb2.confumix");
        if((DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mContext, "key_basic_db_version_for_app_jni", -1) != 8 || !file0.exists() || !this.verifyDbSignature()) && (FlyforbidUtils.copyDataBaseFromAssetOrInternal(this.mContext, "dji.nfzdb2.confumix", file0.getPath()) & FlyforbidUtils.copyDataBaseFromAssetOrInternal(this.mContext, "dji.nfzdb2.sig", this.mContext.getDatabasePath("dji.nfzdb2.sig").getPath())) != 0) {
            DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mContext, "key_basic_db_version_for_app_jni", 8);
        }
    }

    public String getBasicStaticDbNameJni() {
    }

    public String getBasicStaticDbSignatureNameJni() {
    }

    public boolean verifyDbSignature() {
        boolean z;
        FileInputStream fileInputStream1;
        File file0 = this.mContext.getDatabasePath("dji.nfzdb2.confumix");
        File file1 = this.mContext.getDatabasePath("dji.nfzdb2.sig");
        if(!file0.exists()) {
            DJILog.d("DatabaseUpdate", "db file not exist: " + file0.getPath(), new Object[0]);
        }
        if(!file1.exists()) {
            DJILog.d("DatabaseUpdate", "sigFile file not exist: " + file1.getPath(), new Object[0]);
        }
        FileInputStream fileInputStream0 = null;
        try {
            fileInputStream1 = new FileInputStream(file1);
            z = FlyfrbHttpHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOUtils.getFileBytes(file0), IOUtils.getInputStreamBytes(fileInputStream1), FlyfrbHttpHelper.dLO());
            goto label_41;
        }
        catch(IOException iOException0) {
            goto label_16;
            try {
                z = FlyfrbHttpHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOUtils.getFileBytes(file0), IOUtils.getInputStreamBytes(fileInputStream1), FlyfrbHttpHelper.dLO());
                goto label_41;
            }
            catch(IOException iOException0) {
                fileInputStream0 = fileInputStream1;
                try {
                label_16:
                    iOException0.printStackTrace();
                }
                catch(Throwable throwable0) {
                    fileInputStream1 = fileInputStream0;
                    goto label_33;
                }
                if(fileInputStream0 != null) {
                    try {
                        fileInputStream0.close();
                    }
                    catch(IOException iOException1) {
                        iOException1.printStackTrace();
                    }
                }
                Log.e("nfz", "old db verify fail!");
                NFZLogUtil.savedLOGE("old db verify fail!");
                return false;
            }
            catch(Throwable throwable0) {
            }
        }
        catch(Throwable throwable0) {
            fileInputStream1 = fileInputStream0;
        }
    label_33:
        if(fileInputStream1 != null) {
            try {
                fileInputStream1.close();
            }
            catch(IOException iOException2) {
                iOException2.printStackTrace();
            }
        }
        throw throwable0;
        try {
        label_41:
            fileInputStream1.close();
        }
        catch(IOException iOException3) {
            iOException3.printStackTrace();
        }
        return z;
    }
}

