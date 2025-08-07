package dji.thirdparty.plogger;

public final class Settings {
    private LogAdapter logAdapter;
    private LogLevel logLevel;
    private int methodCount;
    private int methodOffset;
    private boolean showThreadInfo;

    public Settings() {
        this.methodCount = 2;
        this.showThreadInfo = true;
        this.methodOffset = 0;
        this.logLevel = LogLevel.FULL;
    }

    public LogAdapter getLogAdapter() {
    }

    public LogLevel getLogLevel() {
    }

    public int getMethodCount() {
        return this.methodCount;
    }

    public int getMethodOffset() {
    }

    public Settings hideThreadInfo() {
    }

    public boolean isShowThreadInfo() {
    }

    public Settings logAdapter(LogAdapter logAdapter0) {
    }

    public Settings logLevel(LogLevel logLevel0) {
    }

    public Settings methodCount(int v) {
    }

    public Settings methodOffset(int v) {
    }

    public void reset() {
    }
}

