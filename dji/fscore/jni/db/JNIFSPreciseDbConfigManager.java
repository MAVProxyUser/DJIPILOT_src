package dji.fscore.jni.db;

import android.content.Context;
import dji.midware.data.forbid.util.FlyforbidUtils;
import dji.midware.util.ContextUtil;
import dji.midware.util.DjiSharedPreferencesManager;
import java.io.File;

public class JNIFSPreciseDbConfigManager {
    private static final String KEY_PRECISE_DB_VERSION_FOR_APP_JNI;
    public static final String PRECISE_STATIC_DB_NAME_JNI;
    private static final int VERSION_PRECISE_DB_FOR_APP_JNI;
    private Context mContext;

    JNIFSPreciseDbConfigManager() {
        this.mContext = ContextUtil.getContext();
        File file0 = this.mContext.getDatabasePath("flysafe_areas_djigo.db.confumix");
        if((DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mContext, "key_precise_db_version_for_app_jni", -1) != 15 || !file0.exists()) && (FlyforbidUtils.copyDataBaseFromAssetOrInternal(this.mContext, "flysafe_areas_djigo.db.confumix", file0.getPath()))) {
            DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mContext, "key_precise_db_version_for_app_jni", 15);
        }
    }

    public String getPreciseStaticDbNameJni() {
        return this.mContext.getDatabasePath("flysafe_areas_djigo.db.confumix").getPath();
    }
}

