package dji.log;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.regex.Pattern;

public class DJILogUtils {
    private static final Pattern ANONYMOUS_CLASS;
    private static final int CALL_STACK_INDEX;
    public static final String FORMAT_1;
    public static final String FORMAT_2;
    private static final String JSON_ARRAY_PREFIX;
    private static final int JSON_INDENT;
    private static final String JSON_INVALID;
    private static final String JSON_OBJECT_PREFIX;
    private static final int MAX_TAG_LENGTH;
    private static final String XMl_INVALID;

    static {
    }

    public static String exceptionToString(Throwable throwable0) {
    }

    public static String format(long v) {
    }

    public static String format(long v, String s) {
    }

    public static String format(Date date0) {
    }

    public static String format(Date date0, String s) {
    }

    static String formatJson(String s) {
    }

    static String formatMessage(String s, Object[] arr_object) {
        return String.format(s, arr_object);
    }

    public static String formatNow() {
    }

    public static String formatNow(String s) {
    }

    static String formatObject(Object object0) {
    }

    static String formatXml(String s) {
    }

    public static String getAllThreadStack() {
    }

    public static String getCurrentStack() {
    }

    public static String getCurrentStack(int v) {
    }

    static String getCurrentStack(int v, int v1) {
    }

    static String getStackTraceString(Throwable throwable0) {
    }

    public static String getThreadStack(Thread thread0) {
    }

    static boolean isOfficial() {
    }

    private static SimpleDateFormat obtainDateFormat(String s) {
    }

    // String Decryptor: 1 succeeded, 0 failed
    static String obtainStackElementTag() {
    }

    static String obtainStackElementTag(int v) {
    }

    public static Date parse(String s) {
    }

    public static Date parse(String s, String s1) {
    }
}

