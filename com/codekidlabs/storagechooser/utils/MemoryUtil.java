package com.codekidlabs.storagechooser.utils;

import android.os.StatFs;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;

public class MemoryUtil {
    private static final String ERROR;
    public static final String bFq;
    public static final String bFr;
    public static final String bFs;
    public static final String bFt;
    public static final String bFu;

    public boolean FC() {
    }

    public int FD() {
        File file0 = new File("/storage");
        ArrayList arrayList0 = new ArrayList();
        Collections.addAll(arrayList0, file0.listFiles());
        for(int v = 0; v < arrayList0.size(); ++v) {
            String s = ((File)arrayList0.get(v)).getName();
            if((s.equals("self")) || (s.equals("knox-emulated")) || (s.equals("sdcard0")) || (s.equals("container"))) {
                arrayList0.remove(v);
            }
        }
        return arrayList0.size();
    }

    public String Kkkkkkkkkkk(long v) {
    }

    public long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, String s) {
        int v1;
        switch(s) {
            case "GiB": {
                v1 = 2;
                break;
            }
            case "KiB": {
                v1 = 0;
                break;
            }
            case "MiB": {
                v1 = 1;
                break;
            }
            default: {
                v1 = -1;
            }
        }
        if(v1 != 0) {
            switch(v1) {
                case 1: {
                    return (long)(((double)v) / 1048576.0);
                }
                case 2: {
                    break;
                }
                default: {
                    return 0L;
                }
            }
            return (long)(((double)v) / 1073741824.0);
        }
        return v / 0x400L;
    }

    public long aa(String s) {
    }

    public long ab(String s) {
        StatFs statFs0 = new StatFs(new File(s).getPath());
        long v = (long)statFs0.getBlockSize();
        return ((long)statFs0.getBlockCount()) * v;
    }
}

