package dji.thirdparty.plogger;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

final class LoggerPrinter implements Printer {
    private static final int ASSERT;
    private static final String BOTTOM_BORDER;
    private static final char BOTTOM_LEFT_CORNER;
    private static final int CHUNK_SIZE;
    private static final int DEBUG;
    private static final String DEFAULT_TAG;
    private static final String DOUBLE_DIVIDER;
    private static final int ERROR;
    private static final char HORIZONTAL_DOUBLE_LINE;
    private static final int INFO;
    private static final int JSON_INDENT;
    private static final String MIDDLE_BORDER;
    private static final char MIDDLE_CORNER;
    private static final int MIN_STACK_OFFSET;
    private static final String SINGLE_DIVIDER;
    private static final String TOP_BORDER;
    private static final char TOP_LEFT_CORNER;
    private static final int VERBOSE;
    private static final int WARN;
    private final ThreadLocal localMethodCount;
    private final ThreadLocal localTag;
    private final Settings settings;
    private String tag;

    public LoggerPrinter() {
        this.localTag = new ThreadLocal();
        this.localMethodCount = new ThreadLocal();
        this.settings = new Settings();
        this.init("PRETTYLOGGER");
    }

    private String createMessage(String s, Object[] arr_object) {
    }

    @Override  // dji.thirdparty.plogger.Printer
    public void d(Object object0) {
    }

    @Override  // dji.thirdparty.plogger.Printer
    public void d(String s, Object[] arr_object) {
    }

    @Override  // dji.thirdparty.plogger.Printer
    public void e(String s, Object[] arr_object) {
    }

    @Override  // dji.thirdparty.plogger.Printer
    public void e(Throwable throwable0, String s, Object[] arr_object) {
    }

    private String formatTag(String s) {
    }

    private int getMethodCount() {
    }

    @Override  // dji.thirdparty.plogger.Printer
    public Settings getSettings() {
    }

    private String getSimpleClassName(String s) {
    }

    private int getStackOffset(StackTraceElement[] arr_stackTraceElement) {
    }

    private String getTag() {
    }

    @Override  // dji.thirdparty.plogger.Printer
    public void i(String s, Object[] arr_object) {
    }

    @Override  // dji.thirdparty.plogger.Printer
    public Settings init(String s) {
    }

    @Override  // dji.thirdparty.plogger.Printer
    public void json(String s) {
        if(Helper.isEmpty(s)) {
            this.d("Empty/Null json content");
            return;
        }
        try {
            String s1 = s.trim();
            if(s1.startsWith("{")) {
                this.d(new JSONObject(s1).toString(2));
                return;
            }
            if(s1.startsWith("[")) {
                this.d(new JSONArray(s1).toString(2));
                return;
            }
            this.e("Invalid Json", new Object[0]);
        }
        catch(JSONException unused_ex) {
            this.e("Invalid Json", new Object[0]);
        }
    }

    private void log(int v, Throwable throwable0, String s, Object[] arr_object) {
        synchronized(this) {
            if(this.settings.getLogLevel() == LogLevel.NONE) {
                return;
            }
            goto label_4;
        }
        return;
        try {
        label_4:
            this.log(v, this.getTag(), this.createMessage(s, arr_object), throwable0);
        }
        catch(Throwable throwable1) {
            throw throwable1;
        }
    }

    @Override  // dji.thirdparty.plogger.Printer
    public void log(int v, String s, String s1, Throwable throwable0) {
    }

    private void logBottomBorder(int v, String s) {
        this.logChunk(v, s, "╚════════════════════════════════════════════════════════════════════════════════════════");
    }

    private void logChunk(int v, String s, String s1) {
    }

    private void logContent(int v, String s, String s1) {
    }

    private void logDivider(int v, String s) {
    }

    private void logHeaderContent(int v, String s, int v1) {
    }

    private void logTopBorder(int v, String s) {
    }

    @Override  // dji.thirdparty.plogger.Printer
    public void resetSettings() {
    }

    @Override  // dji.thirdparty.plogger.Printer
    public Printer t(String s, int v) {
    }

    @Override  // dji.thirdparty.plogger.Printer
    public void v(String s, Object[] arr_object) {
    }

    @Override  // dji.thirdparty.plogger.Printer
    public void w(String s, Object[] arr_object) {
    }

    @Override  // dji.thirdparty.plogger.Printer
    public void wtf(String s, Object[] arr_object) {
    }

    @Override  // dji.thirdparty.plogger.Printer
    public void xml(String s) {
    }
}

