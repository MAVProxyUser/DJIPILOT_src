package com.google.android.exoplayer;

import java.io.IOException;

public interface SampleSource {
    public interface SampleSourceReader {
        boolean continueBuffering(int arg1, long arg2);

        void disable(int arg1);

        void enable(int arg1, long arg2);

        long getBufferedPositionUs();

        MediaFormat getFormat(int arg1);

        int getTrackCount();

        void maybeThrowError() throws IOException;

        boolean prepare(long arg1);

        int readData(int arg1, long arg2, MediaFormatHolder arg3, SampleHolder arg4);

        long readDiscontinuity(int arg1);

        void release();

        void seekToUs(long arg1);
    }

    public static final int END_OF_STREAM;
    public static final int FORMAT_READ;
    public static final int NOTHING_READ;
    public static final long NO_DISCONTINUITY;
    public static final int SAMPLE_READ;

    SampleSourceReader register();
}

