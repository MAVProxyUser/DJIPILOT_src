package dji.log.third;

public final class Settings {
    private LogAdapter logAdapter;
    private LogLevel logLevel;
    private int methodCount;
    private int methodOffset;
    private boolean showThreadInfo;

    public LogAdapter getLogAdapter() {
    }

    public LogLevel getLogLevel() {
    }

    public int getMethodCount() {
    }

    public int getMethodOffset() {
    }

    public Settings hideThreadInfo() {
        this.showThreadInfo = false;
        return this;
    }

    public boolean isShowThreadInfo() {
    }

    public Settings logAdapter(LogAdapter logAdapter0) {
        this.logAdapter = logAdapter0;
        return this;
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

