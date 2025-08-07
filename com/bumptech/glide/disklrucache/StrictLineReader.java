package com.bumptech.glide.disklrucache;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

class StrictLineReader implements Closeable {
    private static final byte CR;
    private static final byte LF;
    private byte[] buf;
    private final Charset charset;
    private int end;
    private final InputStream in;
    private int pos;

    public StrictLineReader(InputStream inputStream0, int v, Charset charset0) {
    }

    public StrictLineReader(InputStream inputStream0, Charset charset0) {
    }

    public boolean AP() {
    }

    private void AQ() throws IOException {
    }

    static Charset Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StrictLineReader strictLineReader0) {
    }

    @Override
    public void close() throws IOException {
    }

    public String readLine() throws IOException {
        int v1;
        InputStream inputStream0 = this.in;
        __monitor_enter(inputStream0);
        try {
            if(this.buf != null) {
                if(this.pos >= this.end) {
                    this.AQ();
                }
                int v = this.pos;
                while(v != this.end) {
                    if(this.buf[v] == 10) {
                        if(v == this.pos) {
                        label_11:
                            v1 = v;
                        }
                        else {
                            v1 = v - 1;
                            if(this.buf[v1] == 13) {
                                goto label_12;
                            }
                            goto label_11;
                        }
                    label_12:
                        String s = new String(this.buf, this.pos, v1 - this.pos, this.charset.name());
                        this.pos = v + 1;
                        __monitor_exit(inputStream0);
                        return s;
                    }
                    ++v;
                }
                com.bumptech.glide.disklrucache.StrictLineReader.1 strictLineReader$10 = new ByteArrayOutputStream(this.end - this.pos + 80) {
                    final StrictLineReader brV;

                    @Override
                    public String toString() {
                    }
                };
            label_19:
                strictLineReader$10.write(this.buf, this.pos, this.end - this.pos);
                this.end = -1;
                this.AQ();
                int v2 = this.pos;
                while(true) {
                    if(v2 == this.end) {
                        goto label_19;
                    }
                    if(this.buf[v2] == 10) {
                        if(v2 != this.pos) {
                            strictLineReader$10.write(this.buf, this.pos, v2 - this.pos);
                        }
                        this.pos = v2 + 1;
                        __monitor_exit(inputStream0);
                        return strictLineReader$10.toString();
                    }
                    ++v2;
                }
            }
            throw new IOException("LineReader is closed");
        label_34:
            __monitor_exit(inputStream0);
        }
        catch(Throwable throwable0) {
            goto label_34;
        }
        throw throwable0;
    }
}

