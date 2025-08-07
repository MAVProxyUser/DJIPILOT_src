package com.autonavi.base.amap.mapcore;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.mapcore.util.hd;
import com.amap.api.mapcore.util.jk;
import com.amap.api.mapcore.util.jm;
import com.autonavi.base.ae.gmap.GLMapEngine.InitParam;
import java.io.File;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class AeUtil {
    public static class UnZipFileBrake {
        public boolean mIsAborted;

    }

    public interface ZipCompressProgressListener {
        void onFinishProgress(long arg1);
    }

    private static final int BUFFER;
    public static final String CONFIGNAME;
    public static final boolean IS_AE;
    public static final String RESZIPNAME;
    public static final String ROOTPATH;
    public static final String ROOT_DATA_PATH_NAME;
    public static final String ROOT_DATA_PATH_OLD_NAME;
    public static final String SO_FILENAME;
    public static final String SO_FILENAME_NAVI;
    public static boolean isNaviSoLoaded;

    static {
    }

    static void access$000(String s, Context context0) {
    }

    private static boolean checkEngineRes(File file0) {
    }

    private static void decompress(File file0, File file1, ZipInputStream zipInputStream0, long v, ZipCompressProgressListener aeUtil$ZipCompressProgressListener0, UnZipFileBrake aeUtil$UnZipFileBrake0) throws Exception {
        int v1 = 0;
        int v2 = 0;
        while(true) {
        label_2:
            ZipEntry zipEntry0 = zipInputStream0.getNextEntry();
            if(zipEntry0 == null) {
                break;
            }
            if(aeUtil$UnZipFileBrake0 != null && (aeUtil$UnZipFileBrake0.mIsAborted)) {
                zipInputStream0.closeEntry();
                return;
            }
            String s = zipEntry0.getName();
            if(!TextUtils.isEmpty(s) && !s.contains("../")) {
                File file2 = new File(file1.getPath() + File.separator + s);
                AeUtil.fileProber(file2);
                if(zipEntry0.isDirectory()) {
                    file2.mkdirs();
                }
                else {
                    v2 += AeUtil.decompressFile(file2, zipInputStream0, ((long)v2), v, aeUtil$ZipCompressProgressListener0, aeUtil$UnZipFileBrake0);
                }
                zipInputStream0.closeEntry();
                goto label_2;
            }
            v1 = 1;
            break;
        }
        if(v1 != 0 && file0 != null) {
            try {
                file0.delete();
            }
            catch(Exception unused_ex) {
            }
        }
    }

    public static void decompress(InputStream inputStream0, String s) throws Exception {
    }

    private static void decompress(InputStream inputStream0, String s, long v, ZipCompressProgressListener aeUtil$ZipCompressProgressListener0) throws Exception {
    }

    private static int decompressFile(File file0, ZipInputStream zipInputStream0, long v, long v1, ZipCompressProgressListener aeUtil$ZipCompressProgressListener0, UnZipFileBrake aeUtil$UnZipFileBrake0) throws Exception {
    }

    private static void fileProber(File file0) {
    }

    public static void initCrashHandle(Context context0, boolean z) {
    }

    public static InitParam initResource(Context context0) {

        final class com.autonavi.base.amap.mapcore.AeUtil.1 extends jk {
            final Context val$context;
            final String val$currentPath;

            com.autonavi.base.amap.mapcore.AeUtil.1(String s, Context context0) {
            }

            @Override  // com.amap.api.mapcore.util.jk
            public void runTask() {
                AeUtil.access$000(this.val$currentPath, this.val$context);
            }
        }

    }

    private static void loadEngineRes(String s, Context context0) {
    }

    public static boolean loadLib(Context context0) {
        try {
            String s = "AMapSDK_MAP_v7_3_0";
            if(jm.a) {
                s = jm.b;
                if(AeUtil.isNaviSoLoaded) {
                    return false;
                }
            }
            System.loadLibrary(s);
            if(jm.a) {
                AeUtil.isNaviSoLoaded = true;
                return true;
            }
        }
        catch(Throwable throwable0) {
            hd.c(throwable0, "AeUtil", "loadLib");
            return false;
        }
        return true;
    }

    public static void readAssetsFileAndSave(String s, String s1, Context context0) {
    }
}

