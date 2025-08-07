package dji.assets.obbdownloader.unzip;

import android.content.Context;
import android.util.Log;
import dji.assets.AssetInstallResult;
import dji.assets.obbdownloader.ObbInfo;
import dji.assets.obbdownloader.common.OriDestDirPair;
import dji.assets.obbdownloader.common.XAPKFile;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public class ObbUnzipHelper {
    private XAPKFile[] iSM;
    private ObbUnzipListener iTi;
    private AssetInstallResult iTj;
    private Context mContext;

    public ObbUnzipHelper(Context context0, ObbInfo obbInfo0) {
    }

    static AssetInstallResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObbUnzipHelper obbUnzipHelper0) {
    }

    static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObbUnzipHelper obbUnzipHelper0) {
        return obbUnzipHelper0.mContext;
    }

    static AssetInstallResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObbUnzipHelper obbUnzipHelper0, AssetInstallResult assetInstallResult0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XAPKFile[] arr_xAPKFile, OriDestDirPair[] arr_oriDestDirPair, ObbUnzipListener obbUnzipListener0) {

        class dji.assets.obbdownloader.unzip.ObbUnzipHelper.1 implements Runnable {
            final XAPKFile[] iTk;
            final OriDestDirPair[] iTl;
            final ObbUnzipListener iTm;
            final ObbUnzipHelper iTn;

            dji.assets.obbdownloader.unzip.ObbUnzipHelper.1(XAPKFile[] arr_xAPKFile, OriDestDirPair[] arr_oriDestDirPair, ObbUnzipListener obbUnzipListener0) {
                ObbUnzipHelper.this = obbUnzipHelper0;
                this.iTk = arr_xAPKFile;
                this.iTl = arr_oriDestDirPair;
                this.iTm = obbUnzipListener0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObbUnzipHelper obbUnzipHelper0, File file0, OriDestDirPair[] arr_oriDestDirPair) throws IOException {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, OriDestDirPair[] arr_oriDestDirPair) throws IOException {
        int v5;
        FileOutputStream fileOutputStream0;
        File file3;
        long v4;
        String s3;
        ZipEntry zipEntry1;
        OutputStream outputStream0;
        Enumeration enumeration1;
        long v1;
        OriDestDirPair[] arr_oriDestDirPair1 = arr_oriDestDirPair;
        Log.d("D-Assets", "unzip started");
        if(!file0.exists()) {
            Log.w("APKExpansionUnzip", "Unzip failed, obb file does not exist");
            return false;
        }
        for(int v = 0; v < arr_oriDestDirPair1.length; ++v) {
            File file1 = new File(arr_oriDestDirPair1[v].iSF);
            if(!file1.exists() && !file1.mkdirs()) {
                Log.w("APKExpansionUnzip", "Unzip failed, create dirs failed");
                return false;
            }
        }
        this.iTi.Fs(0);
        ZipFile zipFile0 = new ZipFile(file0);
        InputStream inputStream0 = null;
        try {
            Enumeration enumeration0 = zipFile0.entries();
            v1 = 0L;
            while(enumeration0.hasMoreElements()) {
                ZipEntry zipEntry0 = (ZipEntry)enumeration0.nextElement();
                if(zipEntry0.isDirectory()) {
                    continue;
                }
                v1 += zipEntry0.getSize();
            }
            enumeration1 = zipFile0.entries();
        }
        catch(Throwable throwable0) {
            outputStream0 = null;
            goto label_108;
        }
        long v2 = 0L;
        int v3 = 0;
        outputStream0 = null;
        try {
            while(true) {
            label_31:
                if(!enumeration1.hasMoreElements()) {
                    goto label_124;
                }
                zipEntry1 = (ZipEntry)enumeration1.nextElement();
                String s = zipEntry1.getName();
                OriDestDirPair oriDestDirPair0 = arr_oriDestDirPair1[0];
                if(s.startsWith("internal")) {
                    oriDestDirPair0 = arr_oriDestDirPair1[1];
                }
                else if(s.startsWith("external")) {
                    oriDestDirPair0 = arr_oriDestDirPair1[0];
                }
                String s1 = oriDestDirPair0.iSF;
                String s2 = zipEntry1.getName();
                s3 = s1 + File.separator + s2.replace(oriDestDirPair0.iSE + File.separator, "");
                Log.d("D-Assets", "destFilePath:" + s3);
                if(zipEntry1.isDirectory()) {
                    File file2 = new File(s3);
                    if(file2.exists()) {
                        goto label_56;
                    }
                    if(file2.mkdirs()) {
                        goto label_65;
                    }
                    Log.w("APKExpansionUnzip", "Unzip failed, create dirs failed");
                    this.iTj = AssetInstallResult.UNZIP_CREATE_DIR_ERROR;
                    break;
                }
                else {
                    goto label_68;
                }
                enumeration1 = enumeration1;
                arr_oriDestDirPair1 = arr_oriDestDirPair;
                v1 = v4;
            }
        }
        catch(Throwable throwable0) {
            goto label_108;
        }
        if(inputStream0 != null) {
            inputStream0.close();
        }
        if(outputStream0 != null) {
            outputStream0.close();
            zipFile0.close();
            return false;
            try {
            label_56:
                if(file2.isDirectory()) {
                    goto label_65;
                }
                Log.w("APKExpansionUnzip", "Unzip failed, dir conflicts");
                this.iTj = AssetInstallResult.UNZIP_DIR_CONFLICT_ERROR;
            }
            catch(Throwable throwable0) {
                goto label_108;
            }
            if(inputStream0 != null) {
                inputStream0.close();
            }
            if(outputStream0 != null) {
                outputStream0.close();
                zipFile0.close();
                return false;
            label_65:
                v3 = v3;
                v4 = v1;
                enumeration1 = enumeration1;
                arr_oriDestDirPair1 = arr_oriDestDirPair;
                v1 = v4;
                goto label_31;
                try {
                label_68:
                    file3 = new File(s3);
                    if(file3.exists()) {
                        goto label_79;
                    }
                    if(file3.createNewFile()) {
                        inputStream0 = zipFile0.getInputStream(zipEntry1);
                        fileOutputStream0 = new FileOutputStream(file3);
                        goto label_94;
                    }
                    Log.w("APKExpansionUnzip", "Unzip failed, create file failed");
                    this.iTj = AssetInstallResult.UNZIP_CREATE_FILE_ERROR;
                }
                catch(Throwable throwable0) {
                    goto label_108;
                }
                if(inputStream0 != null) {
                    inputStream0.close();
                }
                if(outputStream0 != null) {
                    outputStream0.close();
                    zipFile0.close();
                    return false;
                    try {
                    label_79:
                        if(!file3.isDirectory()) {
                            inputStream0 = zipFile0.getInputStream(zipEntry1);
                            fileOutputStream0 = new FileOutputStream(file3);
                            goto label_94;
                        }
                        Log.w("APKExpansionUnzip", "Unzip failed, file conflicts");
                        this.iTj = AssetInstallResult.UNZIP_FILE_CONFLICT_ERROR;
                    }
                    catch(Throwable throwable0) {
                        goto label_108;
                    }
                    if(inputStream0 != null) {
                        inputStream0.close();
                    }
                    if(outputStream0 != null) {
                        outputStream0.close();
                    }
                }
            }
        }
        zipFile0.close();
        return false;
        try {
            inputStream0 = zipFile0.getInputStream(zipEntry1);
            fileOutputStream0 = new FileOutputStream(file3);
            goto label_94;
        }
        catch(Throwable throwable0) {
        }
        goto label_108;
        try {
        label_94:
            byte[] arr_b = new byte[0x4000];
            v5 = v3;
            while(true) {
            label_96:
                int v6 = inputStream0.read(arr_b);
                if(v6 <= 0) {
                    goto label_117;
                }
                fileOutputStream0.write(arr_b, 0, v6);
                v2 += (long)v6;
                int v7 = (int)(100L * v2 / v1);
                int v8 = v7 > 100 ? 100 : v7;
                if(v5 != v8) {
                    this.iTi.Fs(v8);
                    v5 = v8;
                    v1 = v1;
                    goto label_96;
                }
                v1 = v1;
            }
        }
        catch(Throwable throwable0) {
        }
        outputStream0 = fileOutputStream0;
    label_108:
        if(inputStream0 != null) {
            inputStream0.close();
        }
        if(outputStream0 != null) {
            outputStream0.close();
        }
        zipFile0.close();
        throw throwable0;
    label_117:
        v4 = v1;
        v3 = v5;
        outputStream0 = fileOutputStream0;
        enumeration1 = enumeration1;
        arr_oriDestDirPair1 = arr_oriDestDirPair;
        v1 = v4;
        goto label_31;
    label_124:
        if(inputStream0 != null) {
            inputStream0.close();
        }
        if(outputStream0 != null) {
            outputStream0.close();
        }
        zipFile0.close();
        return true;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OriDestDirPair[] arr_oriDestDirPair, ObbUnzipListener obbUnzipListener0) {
    }
}

