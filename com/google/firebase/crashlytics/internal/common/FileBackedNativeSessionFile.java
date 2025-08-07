package com.google.firebase.crashlytics.internal.common;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;

class FileBackedNativeSessionFile implements NativeSessionFile {
    private final String dataTransportFilename;
    private final File file;
    private final String reportsEndpointFilename;

    FileBackedNativeSessionFile(String s, String s1, File file0) {
    }

    @Override  // com.google.firebase.crashlytics.internal.common.NativeSessionFile
    public com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File asFilePayload() {
    }

    private byte[] asGzippedBytes() {
        byte[] arr_b1;
        GZIPOutputStream gZIPOutputStream0;
        ByteArrayOutputStream byteArrayOutputStream0;
        InputStream inputStream0;
        byte[] arr_b = new byte[0x2000];
        try {
            inputStream0 = this.getStream();
        }
        catch(IOException unused_ex) {
            return null;
        }
        try {
            byteArrayOutputStream0 = new ByteArrayOutputStream();
        }
        catch(Throwable throwable0) {
            goto label_26;
        }
        try {
            gZIPOutputStream0 = new GZIPOutputStream(byteArrayOutputStream0);
            if(inputStream0 == null) {
                gZIPOutputStream0.close();
                goto label_6;
            }
            goto label_8;
        }
        catch(Throwable throwable1) {
            goto label_21;
        }
        try {
        label_6:
            byteArrayOutputStream0.close();
        }
        catch(Throwable throwable0) {
            goto label_26;
        }
        return null;
        try {
            while(true) {
            label_8:
                int v = inputStream0.read(arr_b);
                if(v <= 0) {
                    break;
                }
                gZIPOutputStream0.write(arr_b, 0, v);
            }
            gZIPOutputStream0.finish();
            arr_b1 = byteArrayOutputStream0.toByteArray();
            goto label_18;
        }
        catch(Throwable throwable2) {
        }
        try {
            gZIPOutputStream0.close();
        }
        catch(Throwable unused_ex) {
        }
        try {
            throw throwable2;
        label_18:
            gZIPOutputStream0.close();
            goto label_23;
        }
        catch(Throwable throwable1) {
        }
        try {
        label_21:
            byteArrayOutputStream0.close();
        }
        catch(Throwable unused_ex) {
        }
        try {
            throw throwable1;
        label_23:
            byteArrayOutputStream0.close();
            goto label_29;
        }
        catch(Throwable throwable0) {
        label_26:
            if(inputStream0 != null) {
                try {
                    inputStream0.close();
                }
                catch(Throwable unused_ex) {
                }
            }
            try {
                throw throwable0;
            label_29:
                if(inputStream0 != null) {
                    inputStream0.close();
                    return arr_b1;
                }
                return arr_b1;
            }
            catch(IOException unused_ex) {
            }
        }
        return null;
    }

    @Override  // com.google.firebase.crashlytics.internal.common.NativeSessionFile
    public String getReportsEndpointFilename() {
    }

    @Override  // com.google.firebase.crashlytics.internal.common.NativeSessionFile
    public InputStream getStream() {
    }
}

