package dji.midware.media;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.core.util.Pools.SynchronizedPool;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock;
import java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class DJIVideoProcessTimeTest {
    public static class FrameInfo {
        public long id;
        private static SynchronizedPool kHp;
        private static final long[] kPJ;
        public long kPK;
        public long[] kPL;

        static {
        }

        public long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoProcessPoint dJIVideoProcessTimeTest$VideoProcessPoint0) {
            return this.kPL[dJIVideoProcessTimeTest$VideoProcessPoint0.ordinal()];
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoProcessPoint dJIVideoProcessTimeTest$VideoProcessPoint0, long v) {
        }

        private void clear() {
        }

        public static FrameInfo dAs() {
        }

        public void recycle() {
        }
    }

    class FrameInfoQueue {
        private ReentrantReadWriteLock jBB;
        final DJIVideoProcessTimeTest kPI;
        private ReentrantReadWriteLock.ReadLock kPM;
        private ReentrantReadWriteLock.WriteLock kPN;
        private Queue kPO;

        private FrameInfoQueue(DJIVideoProcessTimeTest dJIVideoProcessTimeTest0) {
        }

        FrameInfoQueue(DJIVideoProcessTimeTest dJIVideoProcessTimeTest0, dji.midware.media.DJIVideoProcessTimeTest.1 dJIVideoProcessTimeTest$10) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FrameInfo dJIVideoProcessTimeTest$FrameInfo0) {
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FrameInfo dJIVideoProcessTimeTest$FrameInfo0) {
        }

        public FrameInfo ae(long v) {
        }

        public FrameInfo af(long v) {
            FrameInfo dJIVideoProcessTimeTest$FrameInfo0;
            this.kPM.lock();
            try {
                Iterator iterator0 = this.kPO.iterator();
                while(true) {
                label_2:
                    if(!iterator0.hasNext()) {
                        goto label_12;
                    }
                    Object object0 = iterator0.next();
                    dJIVideoProcessTimeTest$FrameInfo0 = (FrameInfo)object0;
                    break;
                }
            }
            catch(Throwable throwable0) {
                this.kPM.unlock();
                throw throwable0;
            }
            if(dJIVideoProcessTimeTest$FrameInfo0.kPK != v) {
                goto label_2;
            }
            this.kPM.unlock();
            return dJIVideoProcessTimeTest$FrameInfo0;
        label_12:
            this.kPM.unlock();
            return null;
        }

        public void clear() {
        }

        public FrameInfo dAt() {
        }

        public int size() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class VideoProcessPoint extends Enum {
        public static final enum VideoProcessPoint BeforeParse;
        public static final enum VideoProcessPoint DataRead;
        public static final enum VideoProcessPoint DecoderCodecIn;
        public static final enum VideoProcessPoint DecoderCodecOut;
        public static final enum VideoProcessPoint DecoderServerIn;
        public static final enum VideoProcessPoint VideoRecv;
        private static final VideoProcessPoint[] kPP;

        static {
        }

        private VideoProcessPoint(String s, int v) {
        }

        public static VideoProcessPoint valueOf(String s) {
        }

        public static VideoProcessPoint[] values() {
        }
    }

    public interface VideoProcessTimeListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FrameInfo arg1);
    }

    private static final String TAG;
    private boolean enable;
    private Handler handler;
    private static final int kPA;
    private static final int kPB;
    private static final int kPC;
    private static final int kPD;
    private static final int kPE;
    private static DJIVideoProcessTimeTest kPF;
    private LinkedList kPG;
    private FrameInfoQueue kPH;
    private static final int kPz;

    private long Kkkkkkkkkkkkkkkkkkkkkkk(byte[] arr_b, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVideoProcessTimeTest dJIVideoProcessTimeTest0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVideoProcessTimeTest dJIVideoProcessTimeTest0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVideoProcessTimeTest dJIVideoProcessTimeTest0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoProcessTimeListener dJIVideoProcessTimeTest$VideoProcessTimeListener0) {
    }

    static LinkedList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVideoProcessTimeTest dJIVideoProcessTimeTest0) {
        return dJIVideoProcessTimeTest0.kPG;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FrameInfo dJIVideoProcessTimeTest$FrameInfo0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoProcessPoint dJIVideoProcessTimeTest$VideoProcessPoint0, byte[] arr_b, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoProcessPoint dJIVideoProcessTimeTest$VideoProcessPoint0, byte[] arr_b, int v, boolean z) {
        if(!this.enable) {
            return;
        }
        long v1 = System.currentTimeMillis();
        long v2 = this.Kkkkkkkkkkkkkkkkkkkkkkk(arr_b, v);
        if(v2 < 0L) {
            return;
        }
        FrameInfo dJIVideoProcessTimeTest$FrameInfo0 = this.kPH.ae(v2);
        if(dJIVideoProcessTimeTest$FrameInfo0 == null) {
            dJIVideoProcessTimeTest$FrameInfo0 = FrameInfo.dAs();
            dJIVideoProcessTimeTest$FrameInfo0.id = v2;
        }
        dJIVideoProcessTimeTest$FrameInfo0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIVideoProcessTimeTest$VideoProcessPoint0, v1);
        if(z) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIVideoProcessTimeTest$FrameInfo0);
            return;
        }
        this.kPH.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIVideoProcessTimeTest$FrameInfo0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoProcessTimeListener dJIVideoProcessTimeTest$VideoProcessTimeListener0) {
    }

    public void clearListeners() {
    }

    public static DJIVideoProcessTimeTest getInstance() {
    }

    private void start() {
    }

    private void stop() {
    }

    class dji.midware.media.DJIVideoProcessTimeTest.1 extends Handler {
        final DJIVideoProcessTimeTest kPI;

        dji.midware.media.DJIVideoProcessTimeTest.1(DJIVideoProcessTimeTest dJIVideoProcessTimeTest0, Looper looper0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

}

