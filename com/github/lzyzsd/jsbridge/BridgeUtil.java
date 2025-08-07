package com.github.lzyzsd.jsbridge;

import android.content.Context;
import android.webkit.WebView;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class BridgeUtil {
    static final String hTN;
    static final String hTO;
    static final String hTP;
    static final String hTQ;
    static final String hTR;
    static final String hTS;
    static final String hTT;
    static final String hTU;
    static final String hTV;
    public static final String hTW;

    public static String Kkkkkkkkkk(Context context0, String s) {
        String s2;
        InputStream inputStream0;
        try {
            inputStream0 = context0.getAssets().open(s);
        }
        catch(Exception exception0) {
            inputStream0 = null;
            goto label_20;
        }
        catch(Throwable throwable0) {
            inputStream0 = null;
            goto label_25;
        }
        try {
            BufferedReader bufferedReader0 = new BufferedReader(new InputStreamReader(inputStream0));
            StringBuilder stringBuilder0 = new StringBuilder();
            do {
                String s1 = bufferedReader0.readLine();
                if(s1 != null && !s1.matches("^\\s*\\/\\/.*")) {
                    stringBuilder0.append(s1);
                }
            }
            while(s1 != null);
            bufferedReader0.close();
            inputStream0.close();
            s2 = stringBuilder0.toString();
            goto label_28;
        }
        catch(Exception exception0) {
            try {
            label_20:
                exception0.printStackTrace();
            }
            catch(Throwable throwable0) {
                goto label_25;
            }
            if(inputStream0 != null) {
                try {
                    inputStream0.close();
                }
                catch(IOException unused_ex) {
                }
            }
            return null;
        }
        catch(Throwable throwable0) {
        }
    label_25:
        if(inputStream0 != null) {
            try {
                inputStream0.close();
            }
            catch(IOException unused_ex) {
            }
        }
        throw throwable0;
    label_28:
        if(inputStream0 != null) {
            try {
                inputStream0.close();
            }
            catch(IOException unused_ex) {
            }
        }
        return s2;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebView webView0, String s) {
        webView0.loadUrl("javascript:" + BridgeUtil.Kkkkkkkkkk(webView0.getContext(), s));
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebView webView0, String s) {
    }

    public static String pv(String s) {
    }

    public static String pw(String s) {
    }

    public static String px(String s) {
    }
}

