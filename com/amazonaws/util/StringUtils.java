package com.amazonaws.util;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Date;
import java.util.Locale;

public class StringUtils {
    private static final String DEFAULT_ENCODING;
    public static final Charset UTF8;

    static {
        StringUtils.UTF8 = Charset.forName("UTF-8");
    }

    public static String fromBigDecimal(BigDecimal bigDecimal0) {
    }

    public static String fromBigInteger(BigInteger bigInteger0) {
    }

    public static String fromBoolean(Boolean boolean0) {
    }

    public static String fromByte(Byte byte0) {
        return Byte.toString(byte0.byteValue());
    }

    public static String fromByteBuffer(ByteBuffer byteBuffer0) {
    }

    public static String fromDate(Date date0) {
    }

    public static String fromDouble(Double double0) {
    }

    public static String fromFloat(Float float0) {
        return Float.toString(float0.floatValue());
    }

    public static String fromInteger(Integer integer0) {
    }

    public static String fromLong(Long long0) {
    }

    public static String fromString(String s) {
    }

    public static boolean isBlank(CharSequence charSequence0) {
    }

    public static String join(String s, String[] arr_s) {
    }

    public static String lowerCase(String s) {
        if(s == null) {
            return null;
        }
        return s.isEmpty() ? "" : s.toLowerCase(Locale.ENGLISH);
    }

    public static String replace(String s, String s1, String s2) {
        StringBuffer stringBuffer0 = new StringBuffer(s.length());
        stringBuffer0.append(s);
        for(int v = stringBuffer0.indexOf(s1); v != -1; v = stringBuffer0.indexOf(s1)) {
            stringBuffer0 = stringBuffer0.replace(v, s1.length() + v, s2);
        }
        return stringBuffer0.toString();
    }

    public static BigDecimal toBigDecimal(String s) {
    }

    public static BigInteger toBigInteger(String s) {
        return new BigInteger(s);
    }

    public static Boolean toBoolean(StringBuilder stringBuilder0) {
    }

    public static Integer toInteger(StringBuilder stringBuilder0) {
    }

    public static String toString(StringBuilder stringBuilder0) {
    }

    public static String upperCase(String s) {
    }
}

