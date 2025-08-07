package com.facebook.stetho.common;

import java.lang.reflect.Field;
import javax.annotation.Nullable;

public final class ReflectionUtil {
    @Nullable
    public static Object getFieldValue(Field field0, Object object0) {
        try {
            return field0.get(object0);
        }
        catch(IllegalAccessException illegalAccessException0) {
            throw new RuntimeException(illegalAccessException0);
        }
    }

    @Nullable
    public static Class tryGetClassForName(String s) {
        try {
            return Class.forName(s);
        }
        catch(ClassNotFoundException unused_ex) {
            return null;
        }
    }

    public static Field tryGetDeclaredField(Class class0, String s) {
    }
}

