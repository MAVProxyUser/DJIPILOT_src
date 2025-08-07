package com.facebook.stetho.server;

import com.facebook.stetho.common.LogUtil;
import java.io.IOException;
import java.io.InputStream;

public class CompositeInputStream extends InputStream {
    private int mCurrentIndex;
    private final InputStream[] mStreams;

    public CompositeInputStream(InputStream[] arr_inputStream) {
    }

    @Override
    public int available() throws IOException {
    }

    @Override
    public void close() throws IOException {
    }

    private void closeAll(int v) throws IOException {
        IOException iOException0 = null;
        for(int v1 = 0; true; ++v1) {
            InputStream[] arr_inputStream = this.mStreams;
            if(v1 >= arr_inputStream.length) {
                return;
            }
            try {
                arr_inputStream[v1].close();
            }
            catch(IOException iOException1) {
                if(v1 != v && iOException0 != null) {
                    iOException1 = iOException0;
                }
                if(iOException0 != null && iOException0 != iOException1) {
                    LogUtil.w(iOException0, "Suppressing exception");
                }
                iOException0 = iOException1;
            }
        }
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
        int v2;
        do {
            v2 = this.mStreams[this.mCurrentIndex].read(arr_b, v, v1);
        }
        while(v2 == -1 && (this.tryMoveToNextStream()));
        return v2;
    }

    @Override
    public void reset() throws IOException {
    }

    @Override
    public long skip(long v) throws IOException {
    }

    private boolean tryMoveToNextStream() {
    }
}

