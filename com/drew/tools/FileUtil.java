package com.drew.tools;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class FileUtil {
    static final boolean $assertionsDisabled;

    static {
    }

    public static byte[] Illllllllllllllllllllllllllll(File file0) throws IOException {
        int v2;
        FileInputStream fileInputStream1;
        int v = (int)file0.length();
        byte[] arr_b = new byte[v];
        int v1 = 0;
        FileInputStream fileInputStream0 = null;
        try {
            fileInputStream1 = new FileInputStream(file0);
        }
        catch(Throwable throwable0) {
            goto label_14;
        }
        while(v1 != v) {
            try {
                v2 = fileInputStream1.read(arr_b, v1, v - v1);
                goto label_17;
            }
            catch(Throwable throwable0) {
                fileInputStream0 = fileInputStream1;
            }
        label_14:
            if(fileInputStream0 != null) {
                fileInputStream0.close();
            }
            throw throwable0;
        label_17:
            if(v2 == -1) {
                break;
            }
            v1 += v2;
        }
        fileInputStream1.close();
        return arr_b;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, byte[] arr_b) throws IOException {
    }

    public static byte[] pu(String s) throws IOException {
        return FileUtil.Illllllllllllllllllllllllllll(new File(s));
    }
}

