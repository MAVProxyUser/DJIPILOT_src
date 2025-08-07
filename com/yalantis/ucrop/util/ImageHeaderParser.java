package com.yalantis.ucrop.util;

import android.media.ExifInterface;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

public class ImageHeaderParser {
    static class RandomAccessReader {
        private final ByteBuffer data;

        public RandomAccessReader(byte[] arr_b, int v) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteOrder byteOrder0) {
        }

        public int ee(int v) {
        }

        public short ef(int v) {
            return this.data.getShort(v);
        }

        public int length() {
        }
    }

    interface Reader {
        int CH() throws IOException;

        short CI() throws IOException;

        int Wwwwwwwwwwwwwwwwwwww(byte[] arg1, int arg2) throws IOException;

        long skip(long arg1) throws IOException;
    }

    static class StreamReader implements Reader {
        private final InputStream is;

        public StreamReader(InputStream inputStream0) {
        }

        @Override  // com.yalantis.ucrop.util.ImageHeaderParser$Reader
        public int CH() throws IOException {
        }

        @Override  // com.yalantis.ucrop.util.ImageHeaderParser$Reader
        public short CI() throws IOException {
        }

        @Override  // com.yalantis.ucrop.util.ImageHeaderParser$Reader
        public int Wwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v) throws IOException {
        }

        @Override  // com.yalantis.ucrop.util.ImageHeaderParser$Reader
        public long skip(long v) throws IOException {
        }
    }

    private static final String TAG;
    private static final int byA;
    private static final int byB;
    private static final int[] byC;
    private static final int bys;
    private static final int byt;
    private static final int byu;
    private static final String byv;
    private static final byte[] byw;
    private static final int byx;
    private static final int byy;
    private static final int byz;
    public static final int iOD;
    private final Reader iOE;

    static {
        ImageHeaderParser.byw = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));
        ImageHeaderParser.byC = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};
    }

    public ImageHeaderParser(InputStream inputStream0) {
    }

    private static int Lllll(int v, int v1) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v) throws IOException {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RandomAccessReader imageHeaderParser$RandomAccessReader0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExifInterface exifInterface0, int v, int v1, String s) {
    }

    private int cMg() throws IOException {
        long v3;
        int v2;
        int v1;
        do {
            int v = this.iOE.CI();
            if(v != 0xFF) {
                if(Log.isLoggable("ImageHeaderParser", 3)) {
                    Log.d("ImageHeaderParser", "Unknown segmentId=" + v);
                }
                return -1;
            }
            v1 = this.iOE.CI();
            if(v1 == 0xDA) {
                return -1;
            }
            if(v1 == 0xD9) {
                if(Log.isLoggable("ImageHeaderParser", 3)) {
                    Log.d("ImageHeaderParser", "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            v2 = this.iOE.CH() - 2;
            if(v1 == 0xE1) {
                return v2;
            }
            v3 = this.iOE.skip(((long)v2));
        }
        while(v3 == ((long)v2));
        if(Log.isLoggable("ImageHeaderParser", 3)) {
            Log.d("ImageHeaderParser", "Unable to skip enough data, type: " + v1 + ", wanted to skip: " + v2 + ", but actually skipped: " + v3);
        }
        return -1;
    }

    private static boolean ed(int v) {
    }

    public int getOrientation() throws IOException {
    }
}

