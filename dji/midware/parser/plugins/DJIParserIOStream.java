package dji.midware.parser.plugins;

import java.io.IOException;
import java.io.OutputStream;

public class DJIParserIOStream extends OutputStream {
    protected byte[] buf;
    protected int count;
    private byte[] mCopybuffer;
    private byte[] mTempbuffer;
    private byte[] mZerobuffer;
    private String name;
    protected int offset;

    public DJIParserIOStream() {
    }

    public DJIParserIOStream(int v) {
        this.name = "default";
        if(v >= 0) {
            this.buf = new byte[v];
            this.mTempbuffer = new byte[v];
            this.mZerobuffer = new byte[v];
            return;
        }
        throw new IllegalArgumentException(this.name + " size < 0");
    }

    public void Illllllllll(int v, int v1, int v2) {
    }

    protected void RK(int v) {
    }

    public int available() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.count;
    }

    public void clear() {
        __monitor_enter(this);
        this.offset = 0;
        this.count = 0;
        __monitor_exit(this);
    }

    public int read() {
    }

    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }

    public void setName(String s) {
    }

    public void skip(int v) {
    }

    @Override
    public void write(int v) throws IOException {
    }

    @Override
    public void write(byte[] arr_b, int v, int v1) {
    }
}

