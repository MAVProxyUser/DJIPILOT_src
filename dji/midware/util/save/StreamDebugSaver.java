package dji.midware.util.save;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;

public class StreamDebugSaver {
    private static final ThreadLocal DATE_FORMAT;
    public boolean isOpen;
    public static boolean lrs;
    public static final String lrt;
    public static boolean lru;
    public static final String lrv;
    private String lrw;
    private FileOutputStream lrx;
    private static final HashMap lry;
    private long mStartTime;

    static {
        StreamDebugSaver.DATE_FORMAT = new ThreadLocal();
        StreamDebugSaver.lry = new HashMap(2);
    }

    public StreamDebugSaver(String s) {
    }

    public FileOutputStream dJF() throws IOException {
    }

    public void dJG() {
    }

    public static StreamDebugSaver getInstance(String s) {
    }

    public void vp(boolean z) {
    }

    public void write(byte[] arr_b, int v, int v1) {
    }
}

