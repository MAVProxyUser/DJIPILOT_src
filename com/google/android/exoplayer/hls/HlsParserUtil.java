package com.google.android.exoplayer.hls;

import com.google.android.exoplayer.ParserException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class HlsParserUtil {
    private static final String BOOLEAN_NO;
    private static final String BOOLEAN_YES;

    public static Pattern compileBooleanAttrPattern(String s) {
    }

    public static double parseDoubleAttr(String s, Pattern pattern0, String s1) throws ParserException {
    }

    public static int parseIntAttr(String s, Pattern pattern0, String s1) throws ParserException {
        return Integer.parseInt(HlsParserUtil.parseStringAttr(s, pattern0, s1));
    }

    public static boolean parseOptionalBooleanAttr(String s, Pattern pattern0) {
    }

    public static String parseOptionalStringAttr(String s, Pattern pattern0) {
        Matcher matcher0 = pattern0.matcher(s);
        return matcher0.find() ? matcher0.group(1) : null;
    }

    public static String parseStringAttr(String s, Pattern pattern0, String s1) throws ParserException {
    }
}

