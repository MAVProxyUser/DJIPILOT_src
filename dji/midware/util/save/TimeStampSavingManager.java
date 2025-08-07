package dji.midware.util.save;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.util.LinkedList;
import java.util.List;

public class TimeStampSavingManager {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TimeStampSavePoint extends Enum {
        public static final enum TimeStampSavePoint DecoderInput;
        public static final enum TimeStampSavePoint DecoderQueueIn;
        public static final enum TimeStampSavePoint GlYuvSurfaceDisplay;
        public static final enum TimeStampSavePoint Unknown;
        public static final enum TimeStampSavePoint UsbOnGetBodyStream;
        public static final enum TimeStampSavePoint UsbPutVideoBuffer;
        public static final enum TimeStampSavePoint UsbToTrans;
        public static final enum TimeStampSavePoint VideoRecv;
        private static final TimeStampSavePoint[] lsu;

        static {
            TimeStampSavePoint.UsbOnGetBodyStream = new TimeStampSavePoint("UsbOnGetBodyStream", 0);
            TimeStampSavePoint.UsbPutVideoBuffer = new TimeStampSavePoint("UsbPutVideoBuffer", 1);
            TimeStampSavePoint.UsbToTrans = new TimeStampSavePoint("UsbToTrans", 2);
            TimeStampSavePoint.VideoRecv = new TimeStampSavePoint("VideoRecv", 3);
            TimeStampSavePoint.DecoderQueueIn = new TimeStampSavePoint("DecoderQueueIn", 4);
            TimeStampSavePoint.DecoderInput = new TimeStampSavePoint("DecoderInput", 5);
            TimeStampSavePoint.GlYuvSurfaceDisplay = new TimeStampSavePoint("GlYuvSurfaceDisplay", 6);
            TimeStampSavePoint.Unknown = new TimeStampSavePoint("Unknown", 7);
            TimeStampSavePoint.lsu = new TimeStampSavePoint[]{TimeStampSavePoint.UsbOnGetBodyStream, TimeStampSavePoint.UsbPutVideoBuffer, TimeStampSavePoint.UsbToTrans, TimeStampSavePoint.VideoRecv, TimeStampSavePoint.DecoderQueueIn, TimeStampSavePoint.DecoderInput, TimeStampSavePoint.GlYuvSurfaceDisplay, TimeStampSavePoint.Unknown};
        }

        private TimeStampSavePoint(String s, int v) {
        }

        public static TimeStampSavePoint valueOf(String s) {
        }

        public static TimeStampSavePoint[] values() {
        }
    }

    public interface TimeStampSavingListener {
        void gb(List arg1);
    }

    private boolean isRunning;
    private List jOt;
    private Object jVt;
    private static TimeStampSavingManager lsn;
    private static final int lso;
    private static final int lsp;
    private HandlerThread lsq;
    private Handler lsr;
    private TimeStampSaver[] lss;

    public TimeStampSavingManager() {
        this.isRunning = false;
        this.jVt = new Object();
        this.lss = new TimeStampSaver[TimeStampSavePoint.values().length];
        this.jOt = new LinkedList();
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TimeStampSavingManager timeStampSavingManager0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TimeStampSavingListener timeStampSavingManager$TimeStampSavingListener0) {
    }

    private TimeStampSaver Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TimeStampSavePoint timeStampSavingManager$TimeStampSavePoint0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TimeStampSavingManager timeStampSavingManager0, List list0) {
    }

    static TimeStampSaver[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TimeStampSavingManager timeStampSavingManager0) {
        return timeStampSavingManager0.lss;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TimeStampSavePoint timeStampSavingManager$TimeStampSavePoint0, long v, long v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TimeStampSavePoint timeStampSavingManager$TimeStampSavePoint0, byte[] arr_b, int v, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TimeStampSavingListener timeStampSavingManager$TimeStampSavingListener0) {
    }

    public void clearListeners() {
        Object object0 = this.jVt;
        synchronized(object0) {
            this.jOt.clear();
            return;
        }
    }

    private void dJP() {

        class dji.midware.util.save.TimeStampSavingManager.1 extends Handler {
            final TimeStampSavingManager lst;

            dji.midware.util.save.TimeStampSavingManager.1(Looper looper0) {
                TimeStampSavingManager.this = timeStampSavingManager0;
                super(looper0);
            }

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
            }
        }

    }

    private void dJQ() {
    }

    private void gc(List list0) {
    }

    public static TimeStampSavingManager getInstance() {
    }

    public boolean isRunning() {
    }

    public void start() {
    }

    public void stop() {
    }
}

