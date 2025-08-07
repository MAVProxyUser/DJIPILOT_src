package okhttp3.internal.http2;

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

    void clear() {
    }

    int get(int v) {
    }

    boolean getEnablePush(boolean z) {
        return (this.set & 4) != 0 ? this.values[2] == 1 : z;
    }

    int getHeaderTableSize() {
        return (this.set & 2) == 0 ? -1 : this.values[1];
    }

    int getInitialWindowSize() {
    }

    int getMaxConcurrentStreams(int v) {
    }

    int getMaxFrameSize(int v) {
    }

    int getMaxHeaderListSize(int v) {
    }

    boolean isSet(int v) {
    }

    void merge(Settings settings0) {
        for(int v = 0; v < 10; ++v) {
            if(settings0.isSet(v)) {
                this.set(v, settings0.get(v));
            }
        }
    }

    Settings set(int v, int v1) {
    }

    int size() {
    }
}

