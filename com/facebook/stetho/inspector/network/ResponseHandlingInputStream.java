package com.facebook.stetho.inspector.network;

import com.facebook.stetho.inspector.console.CLog;
import com.facebook.stetho.inspector.helper.ChromePeerManager;
import com.facebook.stetho.inspector.protocol.module.Console.MessageLevel;
import com.facebook.stetho.inspector.protocol.module.Console.MessageSource;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.annotation.Nullable;

public final class ResponseHandlingInputStream extends FilterInputStream {
    private static final int BUFFER_SIZE;
    public static final String TAG;
    private boolean mClosed;
    private final CountingOutputStream mDecompressedCounter;
    private boolean mEofSeen;
    private long mLastDecompressedCount;
    private final ChromePeerManager mNetworkPeerManager;
    private final OutputStream mOutputStream;
    private final String mRequestId;
    private final ResponseHandler mResponseHandler;
    private byte[] mSkipBuffer;

    public ResponseHandlingInputStream(InputStream inputStream0, String s, OutputStream outputStream0, @Nullable CountingOutputStream countingOutputStream0, ChromePeerManager chromePeerManager0, ResponseHandler responseHandler0) {
        super(inputStream0);
        this.mLastDecompressedCount = 0L;
        this.mRequestId = s;
        this.mOutputStream = outputStream0;
        this.mDecompressedCounter = countingOutputStream0;
        this.mNetworkPeerManager = chromePeerManager0;
        this.mResponseHandler = responseHandler0;
        this.mClosed = false;
    }

    private int checkEOF(int v) {
    }

    @Override
    public void close() throws IOException {
    }

    private void closeOutputStreamQuietly() {
        __monitor_enter(this);
        if(!this.mClosed) {
            try {
                this.mOutputStream.close();
                this.reportDecodedSizeIfApplicable();
                goto label_12;
            }
            catch(IOException iOException0) {
                try {
                    CLog.writeToConsole(this.mNetworkPeerManager, MessageLevel.ERROR, MessageSource.NETWORK, "Could not close the output stream" + iOException0);
                    goto label_12;
                }
                catch(Throwable throwable0) {
                    try {
                        this.mClosed = true;
                        throw throwable0;
                    label_12:
                        this.mClosed = true;
                    }
                    catch(Throwable throwable1) {
                        __monitor_exit(this);
                        throw throwable1;
                    }
                }
            }
            catch(Throwable throwable0) {
                this.mClosed = true;
                throw throwable0;
            }
        }
        __monitor_exit(this);
    }

    private byte[] getSkipBufferLocked() {
    }

    private IOException handleIOException(IOException iOException0) {
    }

    private void handleIOExceptionWritingToStream(IOException iOException0) {
    }

    @Override
    public void mark(int v) {
    }

    @Override
    public boolean markSupported() {
    }

    @Override
    public int read() throws IOException {
    }

    @Override
    public int read(byte[] arr_b) throws IOException {
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }

    private void reportDecodedSizeIfApplicable() {
    }

    @Override
    public void reset() throws IOException {
    }

    @Override
    public long skip(long v) throws IOException {
    }

    private void writeToOutputStream(int v) {
    }

    private void writeToOutputStream(byte[] arr_b, int v, int v1) {
    }
}

