package com.dji.util;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.dji.api.base.IHttpApi;
import com.dji.config.ApiConfig;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.TimeoutException;

// Possible obfuscator helper class
public class Util {
    static class Worker extends Thread {
        private final Process hoS;
        private Integer hoT;

        private Worker(Process process0) {
            this.hoS = process0;
        }

        Worker(Process process0, com.dji.util.Util.1 util$10) {
        }

        static Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Worker util$Worker0) {
        }

        @Override
        public void run() {
        }
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String[] arr_s) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String[] arr_s) {
        StringBuilder stringBuilder0 = new StringBuilder();
        if((ApiConfig.Nb().isDebug()) && !TextUtils.isEmpty(s1)) {
            stringBuilder0.append(s1);
        }
        else {
            stringBuilder0.append(s);
        }
        if(arr_s != null && arr_s.length > 0) {
            for(int v = 0; v < arr_s.length; ++v) {
                stringBuilder0.append(IHttpApi.bQw);
                stringBuilder0.append(arr_s[v]);
            }
        }
        return stringBuilder0.toString();
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static String Zzzzzzzzzzz(String s, String s1) {
    }

    public static boolean bB(Context context0) {
    }

    private static boolean bC(Context context0) {
    }

    private static boolean bD(Context context0) {
    }

    private static boolean bE(Context context0) {
    }

    private static boolean bl(Context context0) {
    }

    private static int cct() throws IOException, InterruptedException, TimeoutException {
    }

    public static Application getApplication() throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, IllegalAccessException {
    }

    public static String pk(String s) {
    }

    class com.dji.util.Util.1 {
    }

}

