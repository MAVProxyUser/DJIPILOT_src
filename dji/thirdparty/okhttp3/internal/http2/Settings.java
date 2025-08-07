package dji.thirdparty.okhttp3.internal.http2;

public final class Settings {
    static final int COUNT;
    static final int DEFAULT_INITIAL_WINDOW_SIZE;
    static final int ENABLE_PUSH;
    static final int HEADER_TABLE_SIZE;
    static final int INITIAL_WINDOW_SIZE;
    static final int MAX_CONCURRENT_STREAMS;
    static final int MAX_FRAME_SIZE;
    static final int MAX_HEADER_LIST_SIZE;
    private int set;
    private final int[] values;

    public Settings() {
        this.values = new int[10];
    }

    void clear() {
    }

    int get(int v) {
    }

    boolean getEnablePush(boolean z) {
    }

    int getHeaderTableSize() {
    }

    int getInitialWindowSize() {
    }

    int getMaxConcurrentStreams(int v) {
    }

    int getMaxFrameSize(int v) {
        return (this.set & 0x20) == 0 ? v : this.values[5];
    }

    int getMaxHeaderListSize(int v) {
    }

    boolean isSet(int v) {
    }

    void merge(Settings settings0) {
    }

    Settings set(int v, int v1) {
    }

    int size() {
    }
}

