package dji.log;

import android.content.Context;
import android.util.SparseArray;

public class DJILog {
    public interface Callback {
        void doMethod();
    }

    public @interface Level {
    }

    private static final int DEFAULT_ALL_STACK;
    private static final int DEFAULT_START_STACK;
    private static volatile boolean init;
    private static int intervalIndex;
    private static SparseArray startTimes;

    static {
    }

    public static void addInterceptor(Interceptor interceptor0) {
        DJILog.getLogHelper().addInterceptors(interceptor0);
    }

    public static Controller controller() {
        return DJILog.getLogHelper().controller();
    }

    public static void countTime(String s, Callback dJILog$Callback0) {
    }

    public static void d(String s, String s1, Throwable throwable0, Object[] arr_object) {
        DJILog.getLogHelper().d(s, s1, throwable0, arr_object);
    }

    public static void d(String s, String s1, boolean z, boolean z1) {
    }

    public static void d(String s, String s1, Object[] arr_object) {
    }

    public static void d(String s, Object[] arr_object) {
    }

    public static void e(String s, String s1, Throwable throwable0, Object[] arr_object) {
    }

    public static void e(String s, String s1, boolean z, boolean z1) {
    }

    public static void e(String s, String s1, Object[] arr_object) {
    }

    public static void e(String s, Object[] arr_object) {
        DJILog.e("DJIGo", s, arr_object);
    }

    public static void endTimes(int v) {
    }

    public static void endTimesFilter(int v) {
    }

    public static String exceptionToString(Throwable throwable0) {
    }

    public static void flush() {
        DJILog.getLogHelper().flush();
    }

    public static String formatObject(Object object0) {
    }

    // String Decryptor: 2 succeeded, 0 failed
    public static String getCurrentStack() {
    }

    private static DJILogHelper getLogHelper() {
        return DJILogHelper.getInstance();
    }

    private static long[] getPriorityRatio() {
        return DJILog.getLogHelper().getPriorityRatio();
    }

    public static String getRootDirectory() {
    }

    public static boolean hasInit() {
    }

    public static void i(String s, String s1, Throwable throwable0, Object[] arr_object) {
    }

    public static void i(String s, String s1, boolean z, boolean z1) {
    }

    public static void i(String s, String s1, Object[] arr_object) {
    }

    public static void i(String s, Object[] arr_object) {
    }

    public static void init(Context context0) {
    }

    public static void init(Context context0, DJILogFileConfig dJILogFileConfig0, DJILogConsoleConfig dJILogConsoleConfig0) {
    }

    public static void interval() {
    }

    public static void json(int v, String s, String s1) {
        DJILog.getLogHelper().println(v, s, DJILogUtils.formatJson(s1));
    }

    public static void json(String s) {
    }

    public static void json(String s, String s1) {
    }

    public static void logSaveAllThreadStack(String s, Thread thread0, String s1) {
    }

    public static void logSaveStack(String s, Thread thread0, String s1) {
        DJILog.d(s, DJILogUtils.getThreadStack(thread0), new Object[0]);
        DJILog.saveLog(s, DJILogUtils.getThreadStack(thread0), s1);
    }

    public static void logStack() {
    }

    public static void logStack(int v) {
    }

    public static void logStack(String s, int v) {
    }

    public static void logWriteD(String s, String s1) {
    }

    public static void logWriteD(String s, String s1, String s2) {
    }

    public static void logWriteD(String s, String s1, String s2, Object[] arr_object) {
    }

    public static void logWriteE(String s, String s1) {
        DJILog.e(s, s1, new Object[0]);
        DJILog.saveLog(6, s, s1, null);
    }

    public static void logWriteE(String s, String s1, String s2) {
    }

    public static void logWriteE(String s, String s1, String s2, Object[] arr_object) {
    }

    public static void logWriteE(String s, String s1, Object[] arr_object) {
    }

    public static void logWriteI(String s, String s1) {
    }

    public static void logWriteI(String s, String s1, String s2) {
        DJILog.i(s, s1, new Object[0]);
        DJILog.saveLog(4, s, s1, s2);
    }

    public static void logWriteV(String s, String s1) {
    }

    public static void logWriteV(String s, String s1, String s2) {
    }

    public static void logWriteW(String s, String s1) {
    }

    public static void logWriteW(String s, String s1, String s2) {
    }

    public static Controller newController() {
    }

    public static void object(int v, String s, Object object0) {
    }

    public static void object(Object object0) {
    }

    public static void object(String s, Object object0) {
    }

    public static void removeInterceptor(Interceptor interceptor0) {
    }

    public static void save(String s, String s1) {
    }

    public static void saveAsync(String s, String s1) {
    }

    public static void saveConnectDebug(String s) {
    }

    public static void saveExtraLog(String s, String s1) {
    }

    private static void saveExtraLog(String s, String s1, String s2) {
    }

    private static void saveLog(int v, String s, String s1, String s2) {
        DJILog.getLogHelper().saveLog(v, s, s1, s2);
    }

    public static void saveLog(String s) {
    }

    public static void saveLog(String s, String s1) {
    }

    private static void saveLog(String s, String s1, String s2) {
    }

    public static void saveStack(String s) {
    }

    public static void saveStack(String s, int v) {
    }

    private static void saveStack(String s, String s1, int v) {
    }

    public static void setController(Controller controller0) {
    }

    public static void showView(String s) {
    }

    public static void startTime(int v) {
        DJILog.startTimes.put(v, Long.valueOf(System.currentTimeMillis()));
    }

    public static void v(String s, String s1, Throwable throwable0, Object[] arr_object) {
    }

    public static void v(String s, String s1, Object[] arr_object) {
    }

    public static void v(String s, Object[] arr_object) {
    }

    public static void w(String s, String s1, Throwable throwable0, Object[] arr_object) {
        DJILog.getLogHelper().w(s, s1, throwable0, arr_object);
    }

    public static void w(String s, String s1, Object[] arr_object) {
    }

    public static void w(String s, Object[] arr_object) {
    }

    public static void xml(int v, String s, String s1) {
    }

    public static void xml(String s) {
    }

    public static void xml(String s, String s1) {
    }
}

