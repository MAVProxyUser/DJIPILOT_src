package com.amap.api.services.a;

import android.content.Context;
import android.os.Build.VERSION;
import android.os.Environment;
import android.os.storage.StorageManager;
import java.io.Closeable;
import java.lang.reflect.Array;
import java.lang.reflect.Method;

public class bu {
    public static final String a;
    public static final String b;
    public static final String c;

    static {
    }

    private static String a(Context context0, boolean z) {
        String s;
        int v1;
        StorageManager storageManager0 = Build.VERSION.SDK_INT < 9 ? null : ((StorageManager)context0.getSystemService("storage"));
        try {
            Class class0 = Class.forName(bq.c("SYW5kcm9pZC5vcy5zdG9yYWdlLlN0b3JhZ2VWb2x1bWU"));
            Method method0 = storageManager0.getClass().getMethod(bq.c("FZ2V0Vm9sdW1lTGlzdA"));
            Method method1 = class0.getMethod(bq.c("ZZ2V0UGF0aA"));
            Method method2 = class0.getMethod(bq.c("AaXNSZW1vdmFibGUK"));
            Object object0 = method0.invoke(storageManager0);
            int v = Array.getLength(object0);
            v1 = 0;
            while(true) {
            label_8:
                if(v1 >= v) {
                    return null;
                }
                Object object1 = Array.get(object0, v1);
                s = (String)method1.invoke(object1);
                boolean z1 = ((Boolean)method2.invoke(object1)).booleanValue();
                break;
            }
        }
        catch(Throwable unused_ex) {
            return Environment.getExternalStorageDirectory().getAbsolutePath();
        }
        if(z == z1) {
            return s;
        }
        ++v1;
        goto label_8;
    }

    public static void a(Context context0, String s, String s1) {
    }

    private static void a(Closeable closeable0) {
    }
}

