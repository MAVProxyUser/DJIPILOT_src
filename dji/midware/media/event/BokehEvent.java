package dji.midware.media.event;

import android.graphics.Bitmap;

public class BokehEvent {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class BokehType extends Enum {
        public static final enum BokehType DownloadFailure;
        public static final enum BokehType DownloadStart;
        public static final enum BokehType DownloadSuccess;
        public static final enum BokehType Failure;
        public static final enum BokehType Finish;
        public static final enum BokehType Other;
        public static final enum BokehType PreprocessOver;
        public static final enum BokehType PreprocessStart;
        public static final enum BokehType PreprocessTimeout;
        public static final enum BokehType Progress;
        public static final enum BokehType Refresh;
        public static final enum BokehType Start;
        private static final BokehType[] kTM;

        static {
        }

        private BokehType(String s, int v) {
            super(s, v);
        }

        public static BokehType valueOf(String s) {
        }

        public static BokehType[] values() {
        }
    }

    public static final int kTH;
    public BokehType kTI;
    public Bitmap kTJ;
    public Bitmap kTK;
    public Bitmap kTL;
    public String path;
    public int progress;
    public int result;
    public long time;

}

