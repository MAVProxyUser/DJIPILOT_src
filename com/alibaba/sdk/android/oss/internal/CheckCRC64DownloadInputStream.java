package com.alibaba.sdk.android.oss.internal;

import java.io.IOException;
import java.io.InputStream;
import java.util.zip.CheckedInputStream;
import java.util.zip.Checksum;

public class CheckCRC64DownloadInputStream extends CheckedInputStream {
    private long bof;
    private long bog;
    private long boh;
    private String mRequestId;
    private long mTotalLength;

    public CheckCRC64DownloadInputStream(InputStream inputStream0, Checksum checksum0, long v, long v1, String s) {
    }

    private void do(int v) throws IOException {
    }

    @Override
    public int read() throws IOException {
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }

    public long yc() {
    }
}

