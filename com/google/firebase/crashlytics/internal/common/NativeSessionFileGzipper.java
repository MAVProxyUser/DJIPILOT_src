package com.google.firebase.crashlytics.internal.common;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.zip.GZIPOutputStream;

class NativeSessionFileGzipper {
    private static void gzipInputStream(InputStream inputStream0, File file0) throws IOException {
        GZIPOutputStream gZIPOutputStream1;
        if(inputStream0 == null) {
            return;
        }
        byte[] arr_b = new byte[0x2000];
        GZIPOutputStream gZIPOutputStream0 = null;
        try {
            gZIPOutputStream1 = new GZIPOutputStream(new FileOutputStream(file0));
        }
        catch(Throwable throwable0) {
            CommonUtils.closeQuietly(gZIPOutputStream0);
            throw throwable0;
        }
        try {
            while(true) {
                int v = inputStream0.read(arr_b);
                if(v <= 0) {
                    break;
                }
                gZIPOutputStream1.write(arr_b, 0, v);
            }
            gZIPOutputStream1.finish();
        }
        catch(Throwable throwable0) {
            gZIPOutputStream0 = gZIPOutputStream1;
            CommonUtils.closeQuietly(gZIPOutputStream0);
            throw throwable0;
        }
        CommonUtils.closeQuietly(gZIPOutputStream1);
    }

    static void processNativeSessions(File file0, List list0) {
    }
}

