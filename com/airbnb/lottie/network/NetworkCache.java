package com.airbnb.lottie.network;

import android.content.Context;
import androidx.core.util.Pair;
import com.airbnb.lottie.utils.Logger;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

class NetworkCache {
    private final Context appContext;
    private final String url;

    NetworkCache(Context context0, String s) {
    }

    private File Ssssss(String s) throws FileNotFoundException {
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, FileExtension fileExtension0, boolean z) {
    }

    File Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, FileExtension fileExtension0) throws IOException {
        FileOutputStream fileOutputStream0;
        String s = NetworkCache.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.url, fileExtension0, true);
        File file0 = new File(this.appContext.getCacheDir(), s);
        try {
            fileOutputStream0 = new FileOutputStream(file0);
        }
        catch(Throwable throwable0) {
            inputStream0.close();
            throw throwable0;
        }
        try {
            byte[] arr_b = new byte[0x400];
            while(true) {
                int v = inputStream0.read(arr_b);
                if(v == -1) {
                    break;
                }
                fileOutputStream0.write(arr_b, 0, v);
            }
            fileOutputStream0.flush();
            goto label_13;
        }
        catch(Throwable throwable1) {
        }
        try {
            fileOutputStream0.close();
            throw throwable1;
        label_13:
            fileOutputStream0.close();
        }
        catch(Throwable throwable0) {
            inputStream0.close();
            throw throwable0;
        }
        inputStream0.close();
        return file0;
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileExtension fileExtension0) {
        String s = NetworkCache.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.url, fileExtension0, true);
        File file0 = new File(this.appContext.getCacheDir(), s);
        File file1 = new File(file0.getAbsolutePath().replace(".temp", ""));
        boolean z = file0.renameTo(file1);
        Logger.debug(("Copying temp file to real file (" + file1 + ")"));
        if(!z) {
            Logger.warning(("Unable to rename cache file " + file0.getAbsolutePath() + " to " + file1.getAbsolutePath() + "."));
        }
    }

    Pair wv() {
    }
}

