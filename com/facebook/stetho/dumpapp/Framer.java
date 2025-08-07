package com.facebook.stetho.dumpapp;

import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;

class Framer {
    static class ClosedHelper {
        private volatile boolean mClosed;

        private ClosedHelper() {
        }

        ClosedHelper(com.facebook.stetho.dumpapp.Framer.1 framer$10) {
        }

        public void close() {
        }

        public void throwIfClosed() throws IOException {
        }
    }

    class FramingInputStream extends InputStream {
        private final ClosedHelper mClosedHelper;

        private FramingInputStream(Framer framer0) {
        }

        FramingInputStream(Framer framer0, com.facebook.stetho.dumpapp.Framer.1 framer$10) {
        }

        @Override
        public void close() throws IOException {
            this.mClosedHelper.close();
        }

        @Override
        public int read() throws IOException {
        }

        @Override
        public int read(byte[] arr_b) throws IOException {
        }

        @Override
        public int read(byte[] arr_b, int v, int v1) throws IOException {
            this.mClosedHelper.throwIfClosed();
            Framer framer0 = Framer.this;
            __monitor_enter(framer0);
            try {
                Framer.this.writeIntFrame(0x5F, v1);
                int v2 = Framer.this.readFrameType();
                if(v2 == 45) {
                    int v3 = Framer.this.readInt();
                    if(v3 > 0) {
                        if(v3 <= v1) {
                            Framer.access$200(Framer.this).readFully(arr_b, v, v3);
                            __monitor_exit(framer0);
                            return v3;
                        }
                        throw new DumpappFramingException("Expected at most " + v1 + " bytes, got: " + v3);
                    }
                    __monitor_exit(framer0);
                    return v3;
                }
                throw new UnexpectedFrameException(45, ((byte)v2));
            label_16:
                __monitor_exit(framer0);
            }
            catch(Throwable throwable0) {
                goto label_16;
            }
            throw throwable0;
        }

        @Override
        public long skip(long v) throws IOException {
        }
    }

    class FramingOutputStream extends OutputStream {
        private final ClosedHelper mClosedHelper;
        private final byte mPrefix;

        public FramingOutputStream(Framer framer0, byte b) {
        }

        @Override
        public void close() throws IOException {
            this.mClosedHelper.close();
        }

        @Override
        public void write(int v) throws IOException {
        }

        @Override
        public void write(byte[] arr_b) throws IOException {
        }

        @Override
        public void write(byte[] arr_b, int v, int v1) throws IOException {
        }
    }

    public static final byte ENTER_FRAME_PREFIX;
    public static final byte EXIT_FRAME_PREFIX;
    public static final byte STDERR_FRAME_PREFIX;
    public static final byte STDIN_FRAME_PREFIX;
    public static final byte STDIN_REQUEST_FRAME_PREFIX;
    public static final byte STDOUT_FRAME_PREFIX;
    private static final String TAG;
    private final DataInputStream mInput;
    private final DataOutputStream mMultiplexedOutputStream;
    private final PrintStream mStderr;
    private final InputStream mStdin;
    private final PrintStream mStdout;

    public Framer(InputStream inputStream0, OutputStream outputStream0) throws IOException {
        this.mInput = new DataInputStream(inputStream0);
        this.mMultiplexedOutputStream = new DataOutputStream(outputStream0);
        this.mStdin = new FramingInputStream(this, null);
        this.mStdout = new PrintStream(new BufferedOutputStream(new FramingOutputStream(this, 49)));
        this.mStderr = new PrintStream(new FramingOutputStream(this, 50));
    }

    static DataInputStream access$200(Framer framer0) {
    }

    static DataOutputStream access$300(Framer framer0) {
    }

    public PrintStream getStderr() {
        return this.mStderr;
    }

    public InputStream getStdin() {
    }

    public PrintStream getStdout() {
    }

    private static Throwable handleSuppression(Throwable throwable0, Throwable throwable1) {
    }

    public byte readFrameType() throws IOException {
    }

    public int readInt() throws IOException {
    }

    public String readString() throws IOException {
    }

    public void writeBlob(byte[] arr_b, int v, int v1) throws IOException {
    }

    public void writeExitCode(int v) throws IOException {
    }

    public void writeIntFrame(byte b, int v) throws IOException {
    }

    class com.facebook.stetho.dumpapp.Framer.1 {
    }

}

