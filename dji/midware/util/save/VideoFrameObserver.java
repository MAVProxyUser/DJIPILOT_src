package dji.midware.util.save;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock;
import java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class VideoFrameObserver {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TimeSavingPoint extends Enum {
        public static final enum TimeSavingPoint BeforeQueueToCodec;
        public static final enum TimeSavingPoint OutputFrame;
        public static final enum TimeSavingPoint UsbGetBody;
        public static final enum TimeSavingPoint VideoDataRecv;
        private static final TimeSavingPoint[] lsE;

        static {
        }

        private TimeSavingPoint(String s, int v) {
        }

        public static TimeSavingPoint valueOf(String s) {
        }

        public static TimeSavingPoint[] values() {
        }
    }

    public static class VideoFrameInfo {
        public long kOo;
        public long key;
        public long[] lsF;

        public VideoFrameInfo(long v) {
        }

        public long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TimeSavingPoint videoFrameObserver$TimeSavingPoint0) {
            return this.lsF[videoFrameObserver$TimeSavingPoint0.ordinal()];
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TimeSavingPoint videoFrameObserver$TimeSavingPoint0) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(videoFrameObserver$TimeSavingPoint0, System.currentTimeMillis());
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TimeSavingPoint videoFrameObserver$TimeSavingPoint0, long v) {
        }
    }

    public interface VideoFrameObservingListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFrameInfo arg1);
    }

    private static final String TAG;
    private ReentrantReadWriteLock.WriteLock lsA;
    private HashMap lsB;
    private Queue lsC;
    private static final int lsD;
    private static final boolean lsv;
    private static final int lsw;
    private static VideoFrameObserver lsx;
    private ReentrantReadWriteLock lsy;
    private ReentrantReadWriteLock.ReadLock lsz;

    static {
    }

    private VideoFrameObserver() {
        this.lsy = new ReentrantReadWriteLock();
        this.lsz = this.lsy.readLock();
        this.lsA = this.lsy.writeLock();
        this.lsB = new HashMap();
        this.lsC = new LinkedList();
    }

    private int Kkkkk(byte[] arr_b, int v) {
    }

    private long Kkkkkk(byte[] arr_b, int v) {
    }

    private String Kkkkkk(byte[] arr_b, int v, int v1) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte[] arr_b1, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, VideoFrameInfo videoFrameObserver$VideoFrameInfo0) {
    }

    public VideoFrameInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TimeSavingPoint videoFrameObserver$TimeSavingPoint0, long v, boolean z) {
    }

    public VideoFrameInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TimeSavingPoint videoFrameObserver$TimeSavingPoint0, byte[] arr_b, int v, long v1, boolean z) {
    }

    public VideoFrameInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TimeSavingPoint videoFrameObserver$TimeSavingPoint0, byte[] arr_b, int v, boolean z) {
        return null;
    }

    private VideoFrameInfo at(long v) {
    }

    public void bTS() {
    }

    public static void destroy() {
    }

    public static VideoFrameObserver getInstance() {
    }
}

