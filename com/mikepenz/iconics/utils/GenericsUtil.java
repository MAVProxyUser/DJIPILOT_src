package com.mikepenz.iconics.utils;

import android.content.Context;
import java.lang.reflect.Field;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class GenericsUtil {
    public static final GenericsUtil ivZ;

    static {
        GenericsUtil.ivZ = new GenericsUtil();
    }

    private static final String Kkkkkkkk(Context context0, String s) {
    }

    private static final String[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Field[] arr_field) {
    }

    private static final String[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Field[] arr_field) {
    }

    public static final String[] ck(Context context0) {
    }

    @JvmStatic
    public static final String[] cl(Context context0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(context0, "ctx");
        Class class0 = GenericsUtil.sE("com.dji.industry.pilot");
        if(class0 != null) {
            Field[] arr_field = class0.getFields();
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(arr_field, "it.fields");
            String[] arr_s = GenericsUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, arr_field);
            return arr_s == null ? new String[0] : arr_s;
        }
        return new String[0];
    }

    @JvmStatic
    private static final Class sE(String s) {
        try {
            return Class.forName((s + ".R$string"));
        }
        catch(ClassNotFoundException unused_ex) {
            s = StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, '.', "");
            return (StringsKt.isBlank(s) ^ 1) != 0 ? Class.forName((s + ".R$string")) : null;
        }
    }
}

