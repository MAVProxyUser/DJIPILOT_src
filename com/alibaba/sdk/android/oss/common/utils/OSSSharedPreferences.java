package com.alibaba.sdk.android.oss.common.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class OSSSharedPreferences {
    private static OSSSharedPreferences bnA;
    private SharedPreferences bnB;

    private OSSSharedPreferences(Context context0) {
    }

    public static OSSSharedPreferences Illllllllllllllllllllllllllll(Context context0) {
        if(OSSSharedPreferences.bnA == null) {
            Class class0 = OSSSharedPreferences.class;
            synchronized(class0) {
                if(OSSSharedPreferences.bnA == null) {
                    OSSSharedPreferences.bnA = new OSSSharedPreferences(context0);
                }
                return OSSSharedPreferences.bnA;
            }
        }
        return OSSSharedPreferences.bnA;
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkkk(String s, String s1) {
    }

    public String Lll(String s) {
        return this.bnB.getString(s, "");
    }

    public boolean contains(String s) {
        return this.bnB.contains(s);
    }

    public void removeKey(String s) {
    }
}

