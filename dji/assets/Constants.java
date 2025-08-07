package dji.assets;

import android.os.Environment;

public class Constants {
    public static final String ACTION_COPY;
    public static final String ACTION_CREATE;
    public static final String ACTION_DELETE;
    public static final String ACTION_FIND;
    public static final String ANDROID_PATH;
    public static final String ASSETS_EXTERNAL_HEAD;
    public static final String ASSETS_INTERNAL_HEAD;
    public static final boolean DEBUG;
    public static final String DJI_PATH;
    public static final String EXPANSION_PATH;
    public static final int INDEX_COUNT;
    public static final int INDEX_EXTERNAL;
    public static final int INDEX_INTERNAL;
    public static String PACKAGE_NAME;
    public static final String TAG;
    public static final String caN;
    public static final String iRT;
    public static final String iRU;
    public static final String iRV;
    public static final String iRW;
    public static final String iRX;
    public static final String iRY;
    public static final String iRZ;
    public static final String iSa;
    public static final String iSb;
    public static final String iSc;
    public static final String iSd;
    public static final String iSe;
    public static final String iSf;
    public static final String iSg;

    static {
        Constants.DJI_PATH = Environment.getExternalStorageDirectory() + "/DJI/";
        Constants.ANDROID_PATH = Environment.getExternalStorageDirectory() + "/Android/";
    }
}

