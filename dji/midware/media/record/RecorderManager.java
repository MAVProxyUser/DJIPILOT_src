package dji.midware.media.record;

import android.graphics.Bitmap;
import dji.midware.media.DJIVideoUtil;
import dji.midware.media.MediaLogger;
import dji.midware.media.metadata.VideoMetadataManager;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Comparator;
import java.util.HashSet;

public class RecorderManager {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class BufferMode extends Enum {
        public static final enum BufferMode FULL_FRAME_ENCODE;
        public static final enum BufferMode GDR_OFFLINE;
        public static final enum BufferMode GDR_ONLINE;
        public static final enum BufferMode GOP;
        public static final enum BufferMode QUICK_MOVIE;
        public static final enum BufferMode SPEED_ADJUST;
        private static final BufferMode[] ldK;

        static {
        }

        private BufferMode(String s, int v) {
            super(s, v);
        }

        public static BufferMode valueOf(String s) {
        }

        public static BufferMode[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Service_Action extends Enum {
        public static final enum Service_Action END_RECORD;
        public static final enum Service_Action START_RECORD;
        private static final Service_Action[] ldL;

        static {
        }

        private Service_Action(String s, int v) {
            super(s, v);
        }

        public static Service_Action valueOf(String s) {
            return (Service_Action)Enum.valueOf(Service_Action.class, s);
        }

        public static Service_Action[] values() {
        }
    }

    public static class SurfaceSaveEvent {
        private String filePath;

        public SurfaceSaveEvent(String s) {
        }

        public String apI() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class VIDEO_CACHE_EVENT extends Enum {
        public static final enum VIDEO_CACHE_EVENT RELEASE_CACHE_DONE;
        private static final VIDEO_CACHE_EVENT[] ldM;

        static {
        }

        private VIDEO_CACHE_EVENT(String s, int v) {
        }

        public static VIDEO_CACHE_EVENT valueOf(String s) {
            return (VIDEO_CACHE_EVENT)Enum.valueOf(VIDEO_CACHE_EVENT.class, s);
        }

        public static VIDEO_CACHE_EVENT[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Video_Buffer_Notify extends Enum {
        public static final enum Video_Buffer_Notify NO_SPACE;
        private static final Video_Buffer_Notify[] ldN;

        static {
        }

        private Video_Buffer_Notify(String s, int v) {
        }

        public static Video_Buffer_Notify valueOf(String s) {
        }

        public static Video_Buffer_Notify[] values() {
        }
    }

    private static boolean DEBUG;
    public static long GB;
    private static String TAG;
    public static long eLA;
    public static final String ldB;
    private static long ldC;
    public static final long ldD;
    public static int ldE;
    public static int ldF;
    private static boolean ldG;
    public static BufferMode ldH;
    private static RecorderInterface ldI;

    static {
    }

    private static long Illllllllllllll(File file0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, String s) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, HashSet hashSet0) {
    }

    private static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, HashSet hashSet0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BufferMode recorderManager$BufferMode0) {
    }

    public static void ao(long v) {
        RecorderManager.ldC = v;
    }

    public static String cTu() {
    }

    public static boolean dEA() {
    }

    public static boolean dEB() {
        return DJIVideoUtil.dAC() ^ 1;
    }

    public static RecorderInterface dEC() {
        return RecorderManager.ldI;
    }

    public static boolean dED() {
    }

    private static boolean dEE() {

        final class dji.midware.media.record.RecorderManager.1 implements FilenameFilter {
            @Override
            public boolean accept(File file0, String s) {
            }
        }


        final class dji.midware.media.record.RecorderManager.2 implements Comparator {
            dji.midware.media.record.RecorderManager.2() {
                super();
            }

            public int compare(File file0, File file1) {
            }

            @Override
            public int compare(Object object0, Object object1) {
                return this.compare(((File)object0), ((File)object1));
            }
        }

    }

    public static long dEF() {
    }

    private static HashSet dEG() {
    }

    public static void dEH() {
        if(RecorderManager.DEBUG) {
            MediaLogger.yQ("clearBuffer()");
        }
        String s = VideoMetadataManager.dBQ();
        if(s == null) {
            return;
        }
        RecorderManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, RecorderManager.dEG());
    }

    public static long dEx() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static boolean dEy() {
    }

    public static boolean dEz() {
    }

    public static void destroy() {
    }

    public static boolean isRecording() {
    }

    public static void uV(boolean z) {
    }

    public static void uW(boolean z) {
    }

    class dji.midware.media.record.RecorderManager.3 {
        static final int[] ldJ;

        static {
            dji.midware.media.record.RecorderManager.3.ldJ = new int[BufferMode.values().length];
            try {
                dji.midware.media.record.RecorderManager.3.ldJ[BufferMode.GDR_ONLINE.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.record.RecorderManager.3.ldJ[BufferMode.FULL_FRAME_ENCODE.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.record.RecorderManager.3.ldJ[BufferMode.GDR_OFFLINE.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.record.RecorderManager.3.ldJ[BufferMode.GOP.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.record.RecorderManager.3.ldJ[BufferMode.QUICK_MOVIE.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.record.RecorderManager.3.ldJ[BufferMode.SPEED_ADJUST.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

