package com.bumptech.glide.load.resource.bitmap;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class ImageHeaderParser {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ImageType extends Enum {
        private static final ImageType[] $VALUES;
        public static final enum ImageType GIF;
        public static final enum ImageType JPEG;
        public static final enum ImageType PNG;
        public static final enum ImageType PNG_A;
        public static final enum ImageType UNKNOWN;
        private final boolean hasAlpha;

        static {
        }

        private ImageType(String s, int v, boolean z) {
        }

        public boolean hasAlpha() {
        }

        public static ImageType valueOf(String s) {
        }

        public static ImageType[] values() {
        }
    }

    static class RandomAccessReader {
        private final ByteBuffer data;

        public RandomAccessReader(byte[] arr_b) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteOrder byteOrder0) {
        }

        public int ee(int v) {
        }

        public short ef(int v) {
        }

        public int length() {
        }
    }

    static class StreamReader {
        private final InputStream is;

        public StreamReader(InputStream inputStream0) {
        }

        public int CH() throws IOException {
        }

        public short CI() throws IOException {
        }

        public int CJ() throws IOException {
            return this.is.read();
        }

        public int read(byte[] arr_b) throws IOException {
        }

        public long skip(long v) throws IOException {
        }
    }

    private static final String TAG;
    private static final int byA;
    private static final int byB;
    private static final int[] byC;
    private final StreamReader byD;
    private static final int byq;
    private static final int byr;
    private static final int bys;
    private static final int byt;
    private static final int byu;
    private static final String byv;
    private static final byte[] byw;
    private static final int byx;
    private static final int byy;
    private static final int byz;

    static {
    }

    public ImageHeaderParser(InputStream inputStream0) {
    }

    public ImageType CF() throws IOException {
        int v = this.byD.CH();
        if(v == 0xFFD8) {
            return ImageType.JPEG;
        }
        int v1 = v << 16 & 0xFFFF0000 | this.byD.CH() & 0xFFFF;
        if(v1 == 0x89504E47) {
            this.byD.skip(21L);
            return this.byD.CJ() < 3 ? ImageType.PNG : ImageType.PNG_A;
        }
        return v1 >> 8 == 0x474946 ? ImageType.GIF : ImageType.UNKNOWN;
    }

    private byte[] CG() throws IOException {
        long v3;
        int v2;
        int v1;
        do {
            int v = this.byD.CI();
            if(v != 0xFF) {
                if(Log.isLoggable("ImageHeaderParser", 3)) {
                    Log.d("ImageHeaderParser", "Unknown segmentId=" + v);
                }
                return null;
            }
            v1 = this.byD.CI();
            if(v1 == 0xDA) {
                return null;
            }
            if(v1 == 0xD9) {
                if(Log.isLoggable("ImageHeaderParser", 3)) {
                    Log.d("ImageHeaderParser", "Found MARKER_EOI in exif segment");
                }
                return null;
            }
            v2 = this.byD.CH() - 2;
            if(v1 == 0xE1) {
                goto label_19;
            }
            v3 = this.byD.skip(((long)v2));
        }
        while(v3 == ((long)v2));
        if(Log.isLoggable("ImageHeaderParser", 3)) {
            Log.d("ImageHeaderParser", "Unable to skip enough data, type: " + v1 + ", wanted to skip: " + v2 + ", but actually skipped: " + v3);
        }
        return null;
    label_19:
        byte[] arr_b = new byte[v2];
        int v4 = this.byD.read(arr_b);
        if(v4 != v2) {
            if(Log.isLoggable("ImageHeaderParser", 3)) {
                Log.d("ImageHeaderParser", "Unable to read segment data, type: " + 0xE1 + ", length: " + v2 + ", actually read: " + v4);
            }
            return null;
        }
        return arr_b;
    }

    private static int Lllll(int v, int v1) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RandomAccessReader imageHeaderParser$RandomAccessReader0) {
    }

    private static boolean ed(int v) {
    }

    public int getOrientation() throws IOException {
    }

    public boolean hasAlpha() throws IOException {
        return this.CF().hasAlpha();
    }
}

