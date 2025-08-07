package com.google.zxing.client.result;

import com.google.zxing.Result;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

public abstract class ResultParser {
    private static final Pattern AMPERSAND;
    private static final String BYTE_ORDER_MARK;
    private static final Pattern DIGITS;
    private static final Pattern EQUALS;
    private static final ResultParser[] PARSERS;

    static {
    }

    private static void appendKeyValue(CharSequence charSequence0, Map map0) {
    }

    private static int countPrecedingBackslashes(CharSequence charSequence0, int v) {
        int v1 = v - 1;
        int v2 = 0;
        while(v1 >= 0 && charSequence0.charAt(v1) == 92) {
            ++v2;
            --v1;
        }
        return v2;
    }

    protected static String getMassagedText(Result result0) {
    }

    protected static boolean isStringOfDigits(CharSequence charSequence0, int v) {
    }

    protected static boolean isSubstringOfDigits(CharSequence charSequence0, int v, int v1) {
    }

    static String[] matchPrefixedField(String s, String s1, char c, boolean z) {
        int v = s1.length();
        List list0 = null;
        int v1 = 0;
        while(v1 < v) {
            int v2 = s1.indexOf(s, v1);
            if(v2 < 0) {
                break;
            }
            int v3 = v2 + s.length();
            int v4 = v3;
            int v5 = 1;
            while(v5 != 0) {
                int v6 = s1.indexOf(((int)c), v4);
                if(v6 < 0) {
                    v4 = s1.length();
                }
                else {
                    if(ResultParser.countPrecedingBackslashes(s1, v6) % 2 != 0) {
                        v4 = v6 + 1;
                        continue;
                    }
                    if(list0 == null) {
                        list0 = new ArrayList(3);
                    }
                    String s2 = ResultParser.unescapeBackslash(s1.substring(v3, v6));
                    if(z) {
                        s2 = s2.trim();
                    }
                    if(!s2.isEmpty()) {
                        list0.add(s2);
                    }
                    v4 = v6 + 1;
                }
                v5 = 0;
            }
            v1 = v4;
        }
        return list0 == null || (list0.isEmpty()) ? null : ((String[])list0.toArray(new String[list0.size()]));
    }

    static String matchSinglePrefixedField(String s, String s1, char c, boolean z) {
    }

    protected static void maybeAppend(String s, StringBuilder stringBuilder0) {
    }

    protected static void maybeAppend(String[] arr_s, StringBuilder stringBuilder0) {
    }

    protected static String[] maybeWrap(String s) {
    }

    public abstract ParsedResult parse(Result arg1);

    protected static int parseHexDigit(char c) {
    }

    static Map parseNameValuePairs(String s) {
    }

    public static ParsedResult parseResult(Result result0) {
    }

    protected static String unescapeBackslash(String s) {
    }

    static String urlDecode(String s) {
    }
}

