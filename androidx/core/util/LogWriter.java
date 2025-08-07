package androidx.core.util;

import java.io.Writer;

public class LogWriter extends Writer {
    private StringBuilder VY;
    private final String mTag;

    public LogWriter(String s) {
        this.VY = new StringBuilder(0x80);
        this.mTag = s;
    }

    @Override
    public void close() {
        this.hd();
    }

    @Override
    public void flush() {
    }

    private void hd() {
    }

    @Override
    public void write(char[] arr_c, int v, int v1) {
    }
}

