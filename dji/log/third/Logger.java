package dji.log.third;

public final class Logger {
    public static final int ASSERT;
    public static final int DEBUG;
    private static final String DEFAULT_TAG;
    public static final int ERROR;
    public static final int INFO;
    public static final int VERBOSE;
    public static final int WARN;
    private static LoggerPrinter printer;

    static {
    }

    public static void d(Object object0) {
        Logger.printer.d(object0);
    }

    public static void d(String s, Object[] arr_object) {
    }

    public static void e(String s, Object[] arr_object) {
    }

    public static void e(Throwable throwable0, String s, Object[] arr_object) {
    }

    public static void i(String s, Object[] arr_object) {
    }

    public static Settings init() {
    }

    public static Settings init(String s) {
    }

    public static void json(String s) {
    }

    public static void log(int v, String s, String s1, Throwable throwable0) {
    }

    public static void resetSettings() {
    }

    public static Printer t(int v) {
    }

    public static Printer t(String s) {
    }

    public static Printer t(String s, int v) {
    }

    public static void v(String s, Object[] arr_object) {
    }

    public static void w(String s, Object[] arr_object) {
    }

    public static void wtf(String s, Object[] arr_object) {
    }

    public static void xml(String s) {
        Logger.printer.xml(s);
    }
}

