package com.mikepenz.iconics.context;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

public final class ReflectionUtils {
    public static final ReflectionUtils ivw;

    static {
    }

    public final Object Kkkkkkkkkkkkkkk(Class class0) {
    }

    public final Method Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, String s) {
        Method method0;
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(class0, "clazz");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(s, "methodName");
        Method[] arr_method = class0.getMethods();
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(arr_method, "clazz.methods");
        int v = 0;
        while(v < arr_method.length) {
            method0 = arr_method[v];
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(method0, "it");
            if(Intrinsics.areEqual(method0.getName(), s)) {
                goto label_12;
            }
            ++v;
        }
        method0 = null;
    label_12:
        if(method0 != null) {
            method0.setAccessible(true);
            return method0;
        }
        return null;
    }

    public final Field Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, String s) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Method method0, Object[] arr_object) {
    }

    public final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Field field0, Object object0) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Field field0, Object object0, Object object1) {
    }

    public final Object sC(String s) {
    }
}

