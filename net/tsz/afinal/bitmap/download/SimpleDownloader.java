package net.tsz.afinal.bitmap.download;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class SimpleDownloader implements Downloader {
    public class FlushedInputStream extends FilterInputStream {
        final SimpleDownloader nJJ;

        public FlushedInputStream(SimpleDownloader simpleDownloader0, InputStream inputStream0) {
        }

        @Override
        public long skip(long v) throws IOException {
        }
    }

    private static final int IO_BUFFER_SIZE;
    private static final String TAG;

    static {
    }

    @Override  // net.tsz.afinal.bitmap.download.Downloader
    public byte[] download(String s) {
    }

    private byte[] getFromFile(File file0) {
        byte[] arr_b1;
        int v;
        byte[] arr_b;
        ByteArrayOutputStream byteArrayOutputStream0;
        FileInputStream fileInputStream0;
        if(file0 == null) {
            return null;
        }
        try {
            fileInputStream0 = new FileInputStream(file0);
        }
        catch(Exception exception0) {
            fileInputStream0 = null;
            goto label_21;
        }
        catch(Throwable throwable0) {
            fileInputStream0 = null;
            goto label_26;
        }
        try {
            byteArrayOutputStream0 = new ByteArrayOutputStream();
            arr_b = new byte[0x400];
            while(true) {
            label_12:
                v = fileInputStream0.read(arr_b);
                if(v != -1) {
                    goto label_17;
                }
                arr_b1 = byteArrayOutputStream0.toByteArray();
                break;
            }
        }
        catch(Exception exception0) {
            goto label_21;
        }
        catch(Throwable throwable0) {
            goto label_26;
        }
        try {
            fileInputStream0.close();
        }
        catch(IOException unused_ex) {
        }
        return arr_b1;
        try {
        label_17:
            byteArrayOutputStream0.write(arr_b, 0, v);
            goto label_12;
        }
        catch(Exception exception0) {
        }
        catch(Throwable throwable0) {
            goto label_26;
        }
        try {
        label_21:
            Log.e(SimpleDownloader.TAG, "Error in read from file - " + file0 + " : " + exception0);
        }
        catch(Throwable throwable0) {
            goto label_26;
        }
        if(fileInputStream0 != null) {
            try {
                fileInputStream0.close();
            }
            catch(IOException unused_ex) {
            }
        }
        return null;
    label_26:
        if(fileInputStream0 != null) {
            try {
                fileInputStream0.close();
            }
            catch(IOException unused_ex) {
            }
        }
        throw throwable0;
    }

    private byte[] getFromHttp(String s) {
    }
}

