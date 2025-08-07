package org.parboiled.common;

import java.util.Iterator;

public final class StringUtils {
    public static boolean equalsIgnoreCase(String s, String s1) {
    }

    public static String escape(char c) {
    }

    public static String escape(String s) {
    }

    public static boolean isEmpty(String s) {
    }

    public static boolean isNotEmpty(String s) {
    }

    public static String join(Iterable iterable0, String s) {
    }

    public static String join(Iterator iterator0, String s) {
        if(iterator0 == null) {
            return null;
        }
        if(!iterator0.hasNext()) {
            return "";
        }
        Object object0 = iterator0.next();
        if(!iterator0.hasNext()) {
            return Utils.toString(object0);
        }
        StringBuilder stringBuilder0 = new StringBuilder(0x100);
        if(object0 != null) {
            stringBuilder0.append(object0);
        }
        while(iterator0.hasNext()) {
            if(s != null) {
                stringBuilder0.append(s);
            }
            Object object1 = iterator0.next();
            if(object1 == null) {
                continue;
            }
            stringBuilder0.append(object1);
        }
        return stringBuilder0.toString();
    }

    public static String join(Object[] arr_object, String s) {
    }

    public static String join(Object[] arr_object, String s, int v, int v1) {
    }

    public static String left(String s, int v) {
    }

    public static int length(String s) {
    }

    public static String mid(String s, int v, int v1) {
    }

    public static String repeat(char c, int v) {
    }

    public static String right(String s, int v) {
    }

    public static boolean startsWith(String s, String s1) {
    }

    public static String substring(String s, int v) {
    }

    public static String substring(String s, int v, int v1) {
    }
}

