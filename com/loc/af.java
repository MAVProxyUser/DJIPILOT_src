package com.loc;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class af {
    private ai a;
    private SQLiteDatabase b;
    private ae c;
    private static Map d;

    static {
        af.d = new HashMap();
    }

    public af(Context context0, ae ae0) {
    }

    private static ContentValues a(Object object0, ag ag0) {
    }

    private SQLiteDatabase a() {
    }

    private SQLiteDatabase a(boolean z) {
    }

    public static ae a(Class class0) throws IllegalAccessException, InstantiationException {
    }

    private static Object a(Cursor cursor0, Class class0, ag ag0) throws IllegalAccessException, InstantiationException, NoSuchMethodException, InvocationTargetException {
    }

    private static String a(ag ag0) {
    }

    public static String a(Map map0) {
    }

    private static Field[] a(Class class0, boolean z) {
        if(class0 == null) {
            return null;
        }
        return z ? class0.getSuperclass().getDeclaredFields() : class0.getDeclaredFields();
    }

    public final List a(String s, Class class0, boolean z) {
    }

    public final void a(Object object0) {
    }

    public final void a(Object object0, String s) {
    }

    public final void a(String s, Object object0) {
    }

    private static ag b(Class class0) {
        Annotation annotation0 = class0.getAnnotation(ag.class);
        return annotation0 == null ? null : ((ag)annotation0);
    }
}

