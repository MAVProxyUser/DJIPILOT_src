package org.greenrobot.greendao.internal;

import org.greenrobot.greendao.Property;

public class SqlUtils {
    private static final char[] HEX_ARRAY;

    static {
    }

    public static StringBuilder appendColumn(StringBuilder stringBuilder0, String s) {
    }

    public static StringBuilder appendColumn(StringBuilder stringBuilder0, String s, String s1) {
    }

    public static StringBuilder appendColumns(StringBuilder stringBuilder0, String s, String[] arr_s) {
    }

    public static StringBuilder appendColumns(StringBuilder stringBuilder0, String[] arr_s) {
    }

    public static StringBuilder appendColumnsEqValue(StringBuilder stringBuilder0, String s, String[] arr_s) {
    }

    public static StringBuilder appendColumnsEqualPlaceholders(StringBuilder stringBuilder0, String[] arr_s) {
        for(int v = 0; v < arr_s.length; ++v) {
            SqlUtils.appendColumn(stringBuilder0, arr_s[v]).append("=?");
            if(v < arr_s.length - 1) {
                stringBuilder0.append(',');
            }
        }
        return stringBuilder0;
    }

    public static StringBuilder appendPlaceholders(StringBuilder stringBuilder0, int v) {
        for(int v1 = 0; v1 < v; ++v1) {
            if(v1 < v - 1) {
                stringBuilder0.append("?,");
            }
            else {
                stringBuilder0.append('?');
            }
        }
        return stringBuilder0;
    }

    public static StringBuilder appendProperty(StringBuilder stringBuilder0, String s, Property property0) {
    }

    public static String createSqlCount(String s) {
    }

    public static String createSqlDelete(String s, String[] arr_s) {
    }

    public static String createSqlInsert(String s, String s1, String[] arr_s) {
    }

    public static String createSqlSelect(String s, String s1, String[] arr_s, boolean z) {
    }

    public static String createSqlSelectCountStar(String s, String s1) {
    }

    public static String createSqlUpdate(String s, String[] arr_s, String[] arr_s1) {
    }

    public static String escapeBlobArgument(byte[] arr_b) {
    }

    public static String toHex(byte[] arr_b) {
    }
}

